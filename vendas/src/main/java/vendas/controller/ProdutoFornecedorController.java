package vendas.controller;

import java.sql.Connection;

import vendas.dao.ProdutoFornecedorDAO;
import vendas.model.ProdutoFornecedorModel;

public class ProdutoFornecedorController {

    ProdutoFornecedorDAO produtoFornecedorDAO = new ProdutoFornecedorDAO();

    public boolean salvar(ProdutoFornecedorModel pf, Connection conn) {
        if (pf.getFornecedor() == null || pf.getProduto() == null) {
            System.out.println("Fornecedor e Produto são obrigatórios!");
            return false;
        }
        if (pf.getFornecedor().getId() <= 0 || pf.getProduto().getId() <= 0) {
            System.out.println("IDs de fornecedor e produto inválidos!");
            return false;
        }

        return produtoFornecedorDAO.salvar(pf, conn);
    }

    public boolean alterar(ProdutoFornecedorModel pf, Connection conn) {
        if (pf.getId() <= 0) {
            System.out.println("ID inválido!");
            return false;
        }

        return produtoFornecedorDAO.alterar(pf, conn);
    }

    public boolean excluir(int id, Connection conn) {
        if (id <= 0) {
            System.out.println("ID inválido!");
            return false;
        }

        return produtoFornecedorDAO.excluir(id, conn);
    }

    public ProdutoFornecedorModel pesquisar(int id, Connection conn) {
        if (id <= 0) {
            System.out.println("ID inválido!");
            return null;
        }

        ProdutoFornecedorModel pf = produtoFornecedorDAO.pesquisar(id, conn);
        if (pf == null) {
            System.out.println("ProdutoFornecedor não encontrado!");
        }

        return pf;
    }
}