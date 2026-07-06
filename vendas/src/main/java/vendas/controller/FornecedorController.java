package vendas.controller;

import java.util.List;

import org.apache.log4j.Logger;

import vendas.dao.FornecedorDAO;
import vendas.model.Fornecedor;

public class FornecedorController {

    private static final Logger logger = Logger.getLogger(FornecedorController.class);
    private final FornecedorDAO dao = new FornecedorDAO();

    public boolean salvar(Fornecedor fornecedor) {
        if (fornecedor.getNomeFantasia() == null || fornecedor.getNomeFantasia().trim().isEmpty()) {
            return false;
        }
        if (fornecedor.getCnpj() == null || fornecedor.getCnpj().trim().isEmpty()) {
            return false;
        }
        if (dao.buscarPorCnpj(fornecedor.getCnpj()) != null) {
            logger.warn("CNPJ já cadastrado: " + fornecedor.getCnpj());
            return false;
        }
        return dao.salvar(fornecedor);
    }

    public boolean alterar(Fornecedor fornecedor) {
        return dao.alterar(fornecedor);
    }

    public boolean excluir(Fornecedor fornecedor) {
        return dao.excluir(fornecedor);
    }

    public Fornecedor buscarPorId(int id) {
        return dao.buscarPorId(id);
    }

    public Fornecedor buscarPorCnpj(String cnpj) {
        return dao.buscarPorCnpj(cnpj);
    }

    public List<Fornecedor> listarTodos() {
        return dao.listarTodos();
    }
}