package vendas.controller;

import java.util.List;

import org.apache.log4j.Logger;

import vendas.dao.ClienteDAO;
import vendas.model.Cliente;

public class ClienteController {

    private static final Logger logger = Logger.getLogger(ClienteController.class);
    private final ClienteDAO dao = new ClienteDAO();

    public boolean salvar(Cliente cliente) {
        if (cliente.getNome() == null || cliente.getNome().trim().isEmpty()) {
            logger.warn("Tentativa de salvar cliente sem nome");
            return false;
        }
        if (cliente.getCpf() == null || cliente.getCpf().trim().isEmpty()) {
            logger.warn("Tentativa de salvar cliente sem CPF");
            return false;
        }
        if (dao.buscarPorCpf(cliente.getCpf()) != null) {
            logger.warn("CPF já cadastrado: " + cliente.getCpf());
            return false;
        }
        return dao.salvar(cliente);
    }

    public boolean alterar(Cliente cliente) {
        return dao.alterar(cliente);
    }

    public boolean excluir(Cliente cliente) {
        return dao.excluir(cliente);
    }

    public Cliente buscarPorId(int id) {
        return dao.buscarPorId(id);
    }

    public Cliente buscarPorCpf(String cpf) {
        return dao.buscarPorCpf(cpf);
    }

    public List<Cliente> listarTodos() {
        return dao.listarTodos();
    }
}