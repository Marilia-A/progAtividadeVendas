package vendas.controller;

import java.util.List;

import vendas.dao.CompraProdutoDAO;
import vendas.model.CompraProduto;

public class CompraProdutoController {

    private final CompraProdutoDAO dao = new CompraProdutoDAO();

    public boolean salvar(CompraProduto compraProduto) {
        if (compraProduto.getCompra() == null || compraProduto.getProduto() == null) {
            return false;
        }
        if (compraProduto.getQuantidade() <= 0) {
            return false;
        }
        return dao.salvar(compraProduto);
    }

    public boolean alterar(CompraProduto compraProduto) {
        return dao.alterar(compraProduto);
    }

    public boolean excluir(CompraProduto compraProduto) {
        return dao.excluir(compraProduto);
    }

    public CompraProduto buscarPorId(int id) {
        return dao.buscarPorId(id);
    }

    public List<CompraProduto> listarTodos() {
        return dao.listarTodos();
    }
}