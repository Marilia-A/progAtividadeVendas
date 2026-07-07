package vendas.controller;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.log4j.Logger;

import vendas.dao.CompraDAO;
import vendas.dto.CompraRelatorioDTO;
import vendas.model.Compra;
import vendas.model.CompraProduto;
import vendas.model.Financeiro;
import vendas.model.FormaPagamento;
import vendas.model.TipoConta;

public class CompraController {

    private static final Logger logger = Logger.getLogger(CompraController.class);
    private final CompraDAO dao = new CompraDAO();
    private final ProdutoController produtoController = new ProdutoController();
    private final FinanceiroController financeiroController = new FinanceiroController();

    public boolean salvar(Compra compra, FormaPagamento formaPagamento, TipoConta tipoConta) {
        if (compra.getFornecedor() == null) {
            logger.warn("Tentativa de salvar compra sem fornecedor");
            return false;
        }
        if (compra.getItens() == null || compra.getItens().isEmpty()) {
            logger.warn("Tentativa de salvar compra sem itens");
            return false;
        }
        if (formaPagamento == null || tipoConta == null) {
            logger.warn("Compra sem forma de pagamento ou tipo de conta");
            return false;
        }

        double total = 0;
        for (CompraProduto item : compra.getItens()) {
            item.setCompra(compra);
            total += item.getQuantidade() * item.getValorUnitario();
        }
        compra.setValorTotal(total);

        boolean salvo = dao.salvar(compra);
        if (!salvo) return false;

        for (CompraProduto item : compra.getItens()) {
            produtoController.atualizarAposCompra(item.getProduto(), item.getQuantidade(), item.getValorUnitario());
        }

        Financeiro financeiro = financeiroController.gerarDeCompra(compra, formaPagamento, tipoConta);
        if (financeiro == null) {
            logger.error("ATENCAO: compra " + compra.getId() + " salva, mas financeiro NAO foi gerado");
        } else {
            logger.info("Financeiro gerado com sucesso para compra " + compra.getId() + ", financeiro id=" + financeiro.getId());
        }

        return true;
    }

    public boolean alterar(Compra compra) {
        return dao.alterar(compra);
    }

    public boolean excluir(Compra compra) {
        return dao.excluir(compra);
    }

    public Compra buscarPorId(int id) {
        return dao.buscarPorId(id);
    }

    public List<Compra> listarTodos() {
        return dao.listarTodos();
    }

    public List<CompraRelatorioDTO> gerarDadosRelatorio(Date dataInicio, Date dataFim, String fornecedorNome) {
        List<Compra> compras = dao.buscarParaRelatorio(dataInicio, dataFim, fornecedorNome);
        List<CompraRelatorioDTO> dtos = new ArrayList<>();

        for (Compra compra : compras) {
            for (CompraProduto item : compra.getItens()) {
                CompraRelatorioDTO dto = new CompraRelatorioDTO();
                dto.setCompraId(compra.getId());
                dto.setDataCompra(compra.getDataCompra());
                dto.setFornecedorNomeFantasia(compra.getFornecedor().getNomeFantasia());
                dto.setFornecedorCnpj(compra.getFornecedor().getCnpj());
                dto.setProdutoNome(item.getProduto().getNome());
                dto.setQuantidade(item.getQuantidade());
                dto.setValorUnitario(item.getValorUnitario());
                dto.setSubtotal(item.getQuantidade() * item.getValorUnitario());
                dto.setValorTotalCompra(compra.getValorTotal());
                dtos.add(dto);
            }
        }
        return dtos;
    }
}