package vendas.controller;

import java.sql.Connection;

import vendas.dao.ProdutoDAO;
import vendas.model.ProdutoModel;

public class ProdutoController {

    ProdutoDAO produtoDAO = new ProdutoDAO();

    public boolean salvar(ProdutoModel produto, Connection conn) {
        if (produto.getNome() == null || produto.getNome().isEmpty()) {
            System.out.println("Nome do produto é obrigatório!");
            return false;
        }
        if (produto.getCategoria() == null || produto.getCategoria().getId() <= 0) {
            System.out.println("Categoria válida é obrigatória!");
            return false;
        }
        if (produto.getPreco_medio() <= 0) {
            System.out.println("Preço médio deve ser maior que zero!");
            return false;
        }

        return produtoDAO.salvar(produto, conn);
    }

    public boolean alterar(ProdutoModel produto, Connection conn) {
        if (produto.getId() <= 0) {
            System.out.println("ID inválido!");
            return false;
        }

        return produtoDAO.alterar(produto, conn);
    }

    public boolean excluir(int id, Connection conn) {
        if (id <= 0) {
            System.out.println("ID inválido!");
            return false;
        }

        return produtoDAO.excluir(id, conn);
    }

    public ProdutoModel pesquisar(int id, Connection conn) {
        if (id <= 0) {
            System.out.println("ID inválido!");
            return null;
        }

        ProdutoModel produto = produtoDAO.pesquisar(id, conn);
        if (produto == null) {
            System.out.println("Produto não encontrado!");
        }

        return produto;
    }
}

