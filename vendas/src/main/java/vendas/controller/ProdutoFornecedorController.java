package vendas.controller;

import java.util.List;

import vendas.dao.ProdutoFornecedorDAO;
import vendas.model.ProdutoFornecedor;

public class ProdutoFornecedorController {

    private final ProdutoFornecedorDAO dao = new ProdutoFornecedorDAO();

    public boolean salvar(ProdutoFornecedor produtoFornecedor) {
        if (produtoFornecedor.getFornecedor() == null || produtoFornecedor.getProduto() == null) {
            return false;
        }
        return dao.salvar(produtoFornecedor);
    }

    public boolean alterar(ProdutoFornecedor produtoFornecedor) {
        return dao.alterar(produtoFornecedor);
    }

    public boolean excluir(ProdutoFornecedor produtoFornecedor) {
        return dao.excluir(produtoFornecedor);
    }

    public ProdutoFornecedor buscarPorId(int id) {
        return dao.buscarPorId(id);
    }

    public List<ProdutoFornecedor> listarTodos() {
        return dao.listarTodos();
    }
}