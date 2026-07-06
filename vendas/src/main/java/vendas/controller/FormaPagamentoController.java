package vendas.controller;

import vendas.dao.FormaPagamentoDAO;
import vendas.model.FormaPagamento;

import java.util.List;

public class FormaPagamentoController {

    private final FormaPagamentoDAO dao = new FormaPagamentoDAO();

    public boolean salvar(FormaPagamento formaPagamento) {
        if (formaPagamento.getNome() == null || formaPagamento.getNome().trim().isEmpty()) {
            return false;
        }
        if (formaPagamento.getQtdeParcela() <= 0) {
            return false;
        }
        return dao.salvar(formaPagamento);
    }

    public boolean alterar(FormaPagamento formaPagamento) {
        return dao.alterar(formaPagamento);
    }

    public boolean excluir(FormaPagamento formaPagamento) {
        return dao.excluir(formaPagamento);
    }

    public FormaPagamento buscarPorId(int id) {
        return dao.buscarPorId(id);
    }

    public List<FormaPagamento> listarTodos() {
        return dao.listarTodos();
    }
}