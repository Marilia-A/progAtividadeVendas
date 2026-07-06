package vendas.controller;

import vendas.dao.VendaDAO;
import vendas.dto.VendaRelatorioDTO;
import vendas.model.FormaPagamento;
import vendas.model.TipoConta;
import vendas.model.Venda;
import vendas.model.VendaProduto;
import org.apache.log4j.Logger;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class VendaController {

    private static final Logger logger = Logger.getLogger(VendaController.class);
    private final VendaDAO dao = new VendaDAO();
    private final ProdutoController produtoController = new ProdutoController();
    private final FinanceiroController financeiroController = new FinanceiroController();

    public boolean salvar(Venda venda, FormaPagamento formaPagamento, TipoConta tipoConta) {
        if (venda.getCliente() == null) {
            logger.warn("Tentativa de salvar venda sem cliente");
            return false;
        }
        if (venda.getItens() == null || venda.getItens().isEmpty()) {
            logger.warn("Tentativa de salvar venda sem itens");
            return false;
        }
        if (formaPagamento == null || tipoConta == null) {
            logger.warn("Venda sem forma de pagamento ou tipo de conta");
            return false;
        }

        long vendasNoMes = dao.contarVendasPorCpfNoMes(venda.getCliente().getCpf(), venda.getDataVenda());
        if (vendasNoMes >= 3) {
            logger.warn("Limite de vendas mensais atingido para CPF " + venda.getCliente().getCpf());
            return false;
        }

        for (VendaProduto item : venda.getItens()) {
            if (!produtoController.validarEstoqueSuficiente(item.getProduto(), item.getQuantidade())) {
                logger.warn("Estoque insuficiente para produto " + item.getProduto().getId());
                return false;
            }
        }

        double total = 0;
        for (VendaProduto item : venda.getItens()) {
            item.setVenda(venda);
            total += item.getQuantidade() * item.getPrecoUnitario();
        }
        venda.setValorTotal(total);

        boolean salvo = dao.salvar(venda);
        if (!salvo) return false;

        for (VendaProduto item : venda.getItens()) {
            produtoController.atualizarAposVenda(item.getProduto(), item.getQuantidade(), item.getPrecoUnitario());
        }

        financeiroController.gerarDeVenda(venda, formaPagamento, tipoConta);

        return true;
    }

    public boolean alterar(Venda venda) {
        return dao.alterar(venda);
    }

    public boolean excluir(Venda venda) {
        return dao.excluir(venda);
    }

    public Venda buscarPorId(int id) {
        return dao.buscarPorId(id);
    }

    public List<Venda> listarTodos() {
        return dao.listarTodos();
    }

    public List<VendaRelatorioDTO> gerarDadosRelatorio(Date dataInicio, Date dataFim, String clienteNome) {
        List<Venda> vendas = dao.buscarParaRelatorio(dataInicio, dataFim, clienteNome);
        List<VendaRelatorioDTO> dtos = new ArrayList<>();

        for (Venda venda : vendas) {
            for (VendaProduto item : venda.getItens()) {
                VendaRelatorioDTO dto = new VendaRelatorioDTO();
                dto.setVendaId(venda.getId());
                dto.setDataVenda(venda.getDataVenda());
                dto.setClienteNome(venda.getCliente().getNome());
                dto.setClienteCpf(venda.getCliente().getCpf());
                dto.setProdutoNome(item.getProduto().getNome());
                dto.setQuantidade(item.getQuantidade());
                dto.setPrecoUnitario(item.getPrecoUnitario());
                dto.setSubtotal(item.getQuantidade() * item.getPrecoUnitario());
                dto.setValorTotalVenda(venda.getValorTotal());
                dtos.add(dto);
            }
        }
        return dtos;
    }
}