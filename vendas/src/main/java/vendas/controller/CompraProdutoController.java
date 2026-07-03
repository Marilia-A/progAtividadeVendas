package vendas.controller;

import java.sql.Connection;

import vendas.dao.CompraProdutoDAO;
import vendas.model.CompraProdutoModel;

public class CompraProdutoController {

    CompraProdutoDAO compraProdutoDAO = new CompraProdutoDAO();

    public boolean salvar(CompraProdutoModel compraProduto, Connection conn) {
        if (compraProduto.getCompra() == null || compraProduto.getProduto() == null) {
            System.out.println("Compra e Produto são obrigatórios!");
            return false;
        }
        if (compraProduto.getCompra().getId() <= 0 || compraProduto.getProduto().getId() <= 0) {
            System.out.println("IDs de compra e produto inválidos!");
            return false;
        }

        return compraProdutoDAO.salvar(compraProduto, conn);
    }

    public boolean alterar(CompraProdutoModel compraProduto, Connection conn) {
        if (compraProduto.getId() <= 0) {
            System.out.println("ID inválido!");
            return false;
        }

        return compraProdutoDAO.alterar(compraProduto, conn);
    }

    public boolean excluir(int id, Connection conn) {
        if (id <= 0) {
            System.out.println("ID inválido!");
            return false;
        }

        return compraProdutoDAO.excluir(id, conn);
    }

    public CompraProdutoModel pesquisar(int id, Connection conn) {
        if (id <= 0) {
            System.out.println("ID inválido!");
            return null;
        }

        CompraProdutoModel compraProduto = compraProdutoDAO.pesquisar(id, conn);
        if (compraProduto == null) {
            System.out.println("CompraProduto não encontrado!");
        }

        return compraProduto;
    }
}