package vendas.controller;

import vendas.dao.TipoContaDAO;
import vendas.model.TipoConta;

import java.util.List;

public class TipoContaController {

    private final TipoContaDAO dao = new TipoContaDAO();

    public boolean salvar(TipoConta tipoConta) {
        if (tipoConta.getDescricao() == null || tipoConta.getDescricao().trim().isEmpty()) {
            return false;
        }
        return dao.salvar(tipoConta);
    }

    public boolean alterar(TipoConta tipoConta) {
        return dao.alterar(tipoConta);
    }

    public boolean excluir(TipoConta tipoConta) {
        return dao.excluir(tipoConta);
    }

    public TipoConta buscarPorId(int id) {
        return dao.buscarPorId(id);
    }

    public List<TipoConta> listarTodos() {
        return dao.listarTodos();
    }
}