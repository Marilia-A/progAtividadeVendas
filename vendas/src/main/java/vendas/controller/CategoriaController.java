package vendas.controller;

import java.util.List;

import org.apache.log4j.Logger;

import vendas.dao.CategoriaDAO;
import vendas.model.Categoria;

public class CategoriaController {

    private static final Logger logger = Logger.getLogger(CategoriaController.class);
    private final CategoriaDAO dao = new CategoriaDAO();

    public boolean salvar(Categoria categoria) {
        if (categoria.getNome() == null || categoria.getNome().trim().isEmpty()) {
            logger.warn("Tentativa de salvar categoria sem nome");
            return false;
        }
        return dao.salvar(categoria);
    }

    public boolean alterar(Categoria categoria) {
        return dao.alterar(categoria);
    }

    public boolean excluir(Categoria categoria) {
        return dao.excluir(categoria);
    }

    public Categoria buscarPorId(int id) {
        return dao.buscarPorId(id);
    }

    public List<Categoria> listarTodos() {
        return dao.listarTodos();
    }
}