package vendas.controller;

import java.sql.Connection;

import vendas.dao.VendaDAO;
import vendas.model.VendaModel;

public class VendaController {

    VendaDAO vendaDAO = new VendaDAO();

    public boolean salvar(VendaModel venda, Connection conn) {
        if (venda.getData_venda() == null) {
            System.out.println("Data da venda é obrigatória!");
            return false;
        }
        if (venda.getValor_total() <= 0) {
            System.out.println("Valor total deve ser maior que zero!");
            return false;
        }

        return vendaDAO.salvar(venda, conn);
    }

    public boolean alterar(VendaModel venda, Connection conn) {
        if (venda.getId() <= 0) {
            System.out.println("ID inválido!");
            return false;
        }

        return vendaDAO.alterar(venda, conn);
    }

    public boolean excluir(int id, Connection conn) {
        if (id <= 0) {
            System.out.println("ID inválido!");
            return false;
        }

        return vendaDAO.excluir(id, conn);
    }

    public VendaModel pesquisar(int id, Connection conn) {
        if (id <= 0) {
            System.out.println("ID inválido!");
            return null;
        }

        VendaModel venda = vendaDAO.pesquisar(id, conn);
        if (venda == null) {
            System.out.println("Venda não encontrada!");
        }

        return venda;
    }
}