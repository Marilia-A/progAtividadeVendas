package vendas.controller;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import org.apache.log4j.Logger;

import vendas.dao.FinanceiroDAO;
import vendas.model.Compra;
import vendas.model.Financeiro;
import vendas.model.FinanceiroParcela;
import vendas.model.FormaPagamento;
import vendas.model.TipoConta;
import vendas.model.Venda;

public class FinanceiroController {

    private static final Logger logger = Logger.getLogger(FinanceiroController.class);
    private final FinanceiroDAO dao = new FinanceiroDAO();
    private final FinanceiroParcelaController parcelaController = new FinanceiroParcelaController();

    public Financeiro gerarDeCompra(Compra compra, FormaPagamento formaPagamento, TipoConta tipoConta) {
        Financeiro financeiro = new Financeiro();
        financeiro.setDataConta(compra.getDataCompra());
        financeiro.setPagarOuReceber(0);
        financeiro.setCompra(compra);
        financeiro.setFormaPagamento(formaPagamento);

        boolean salvo = dao.salvar(financeiro);
        if (!salvo) {
            logger.warn("Falha ao gerar financeiro de compra " + compra.getId());
            return null;
        }

        gerarParcelas(financeiro, compra.getValorTotal(), formaPagamento, tipoConta);
        return financeiro;
    }

    public Financeiro gerarDeVenda(Venda venda, FormaPagamento formaPagamento, TipoConta tipoConta) {
        Financeiro financeiro = new Financeiro();
        financeiro.setDataConta(venda.getDataVenda());
        financeiro.setPagarOuReceber(1);
        financeiro.setVenda(venda);
        financeiro.setFormaPagamento(formaPagamento);

        boolean salvo = dao.salvar(financeiro);
        if (!salvo) {
            logger.warn("Falha ao gerar financeiro de venda " + venda.getId());
            return null;
        }

        gerarParcelas(financeiro, venda.getValorTotal(), formaPagamento, tipoConta);
        return financeiro;
    }

    private void gerarParcelas(Financeiro financeiro, double valorTotal, FormaPagamento formaPagamento, TipoConta tipoConta) {
        int qtdeParcela = formaPagamento.getQtdeParcela() <= 0 ? 1 : formaPagamento.getQtdeParcela();
        double valorParcela = valorTotal / qtdeParcela;

        List<FinanceiroParcela> parcelas = new ArrayList<>();
        for (int i = 1; i <= qtdeParcela; i++) {
            Calendar vencimento = Calendar.getInstance();
            vencimento.setTime(financeiro.getDataConta());
            vencimento.add(Calendar.DAY_OF_MONTH, formaPagamento.getPrazo() * i);

            FinanceiroParcela parcela = new FinanceiroParcela();
            parcela.setNParcela(i);
            parcela.setDataVencimento(vencimento.getTime());
            parcela.setValorOriginal(valorParcela);
            parcela.setValorFinal(valorParcela);
            parcela.setStatus(0);
            parcela.setFinanceiro(financeiro);
            parcela.setTipoConta(tipoConta);

            parcelaController.salvar(parcela);
            parcelas.add(parcela);
        }
        financeiro.setParcelas(parcelas);
    }

    public boolean alterar(Financeiro financeiro) {
        return dao.alterar(financeiro);
    }

    public boolean excluir(Financeiro financeiro) {
        return dao.excluir(financeiro);
    }

    public Financeiro buscarPorId(int id) {
        return dao.buscarPorId(id);
    }

    public List<Financeiro> listarTodos() {
        return dao.listarTodos();
    }
}