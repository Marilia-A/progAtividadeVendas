package vendas.controller;

import java.sql.Connection;

import vendas.dao.CategoriaDAO;
import vendas.model.CategoriaModel;

public class CategoriaController {

    CategoriaDAO categoriaDAO = new CategoriaDAO();

    public boolean salvar(CategoriaModel categoria, Connection conn) {


        
        if (categoria.getNome() == null || categoria.getNome().isEmpty()) {
            System.out.println("Nome da categoria é obrigatório!");
            return false;
        }

        return categoriaDAO.salvar(categoria, conn);
    }

    public boolean alterar(CategoriaModel categoria, Connection conn) {
        if (categoria.getId() <= 0) {
            System.out.println("ID inválido!");
            return false;
        }

        return categoriaDAO.alterar(categoria, conn);
    }

    public boolean excluir(int id, Connection conn) {
        if (id <= 0) {
            System.out.println("ID inválido!");
            return false;
        }

        return categoriaDAO.excluir(id, conn);
    }

    public CategoriaModel pesquisar(int id, Connection conn) {
        if (id <= 0) {
            System.out.println("ID inválido!");
            return null;
        }

        CategoriaModel categoria = categoriaDAO.pesquisar(id, conn);
        if (categoria == null) {
            System.out.println("Categoria não encontrada!");
        }

        return categoria;
    }
}