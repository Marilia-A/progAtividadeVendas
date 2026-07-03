package vendas.controller;

import java.sql.Connection;

import vendas.dao.ClienteDAO;
import vendas.model.ClienteModel;

public class ClienteController {

    ClienteDAO clienteDAO = new ClienteDAO();

    public boolean salvar(ClienteModel cliente, Connection conn) {
        if (cliente.getNome() == null || cliente.getNome().isEmpty()) {
            System.out.println("Nome do cliente é obrigatório!");
            return false;
        }
        if (cliente.getCpf() == null || cliente.getCpf().isEmpty()) {
            System.out.println("CPF é obrigatório!");
            return false;
        }

        return clienteDAO.salvar(cliente, conn);
    }

    public boolean alterar(ClienteModel cliente, Connection conn) {
        if (cliente.getId() <= 0) {
            System.out.println("ID inválido!");
            return false;
        }

        return clienteDAO.alterar(cliente, conn);
    }

    public boolean excluir(int id, Connection conn) {
        if (id <= 0) {
            System.out.println("ID inválido!");
            return false;
        }

        return clienteDAO.excluir(id, conn);
    }

    public ClienteModel pesquisar(int id, Connection conn) {
        if (id <= 0) {
            System.out.println("ID inválido!");
            return null;
        }

        ClienteModel cliente = clienteDAO.pesquisar(id, conn);
        if (cliente == null) {
            System.out.println("Cliente não encontrado!");
        }

        return cliente;
    }
}