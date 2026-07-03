package vendas.controller;

import java.sql.Connection;

import vendas.dao.FornecedorDAO;
import vendas.model.FornecedorModel;

public class FornecedorController {

    FornecedorDAO fornecedorDAO = new FornecedorDAO();

    public boolean salvar(FornecedorModel fornecedor, Connection conn) {
        if (fornecedor.getNome_fantasia() == null || fornecedor.getNome_fantasia().isEmpty()) {
            System.out.println("Nome fantasia é obrigatório!");
            return false;
        }
        if (fornecedor.getCnpj() == null || fornecedor.getCnpj().isEmpty()) {
            System.out.println("CNPJ é obrigatório!");
            return false;
        }

        return fornecedorDAO.salvar(fornecedor, conn);
    }

    public boolean alterar(FornecedorModel fornecedor, Connection conn) {
        if (fornecedor.getId() <= 0) {
            System.out.println("ID inválido!");
            return false;
        }

        return fornecedorDAO.alterar(fornecedor, conn);
    }

    public boolean excluir(int id, Connection conn) {
        if (id <= 0) {
            System.out.println("ID inválido!");
            return false;
        }

        return fornecedorDAO.excluir(id, conn);
    }

    public FornecedorModel pesquisar(int id, Connection conn) {
        if (id <= 0) {
            System.out.println("ID inválido!");
            return null;
        }

        FornecedorModel fornecedor = fornecedorDAO.pesquisar(id, conn);
        if (fornecedor == null) {
            System.out.println("Fornecedor não encontrado!");
        }

        return fornecedor;
    }
}