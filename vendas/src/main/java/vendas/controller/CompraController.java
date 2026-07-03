package vendas.controller;

import java.sql.Connection;

import vendas.dao.CompraDAO;
import vendas.model.CompraModel;

public class CompraController {

    CompraDAO compraDAO = new CompraDAO();

    public boolean salvar(CompraModel compra, Connection conn) {
        if (compra.getData_compra() == null) {
            System.out.println("Data da compra é obrigatória!");
            return false;
        }
        if (compra.getValor_total() <= 0) {
            System.out.println("Valor total deve ser maior que zero!");
            return false;
        }

        return compraDAO.salvar(compra, conn);
    }

    public boolean alterar(CompraModel compra, Connection conn) {
        if (compra.getId() <= 0) {
            System.out.println("ID inválido!");
            return false;
        }

        return compraDAO.alterar(compra, conn);
    }

    public boolean excluir(int id, Connection conn) {
        if (id <= 0) {
            System.out.println("ID inválido!");
            return false;
        }

        return compraDAO.excluir(id, conn);
    }

    public CompraModel pesquisar(int id, Connection conn) {
        if (id <= 0) {
            System.out.println("ID inválido!");
            return null;
        }

        CompraModel compra = compraDAO.pesquisar(id, conn);
        if (compra == null) {
            System.out.println("Compra não encontrada!");
        }

        return compra;
    }
}