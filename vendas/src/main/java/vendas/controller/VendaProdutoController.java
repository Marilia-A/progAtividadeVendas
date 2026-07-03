package vendas.controller;

import java.sql.Connection;

import vendas.dao.VendaProdutoDAO;
import vendas.model.VendaProdutoModel;

public class VendaProdutoController {

    VendaProdutoDAO vendaProdutoDAO = new VendaProdutoDAO();

    public boolean salvar(VendaProdutoModel vendaProduto, Connection conn) {
        if (vendaProduto.getVenda() == null || vendaProduto.getProduto() == null) {
            System.out.println("Venda e Produto são obrigatórios!");
            return false;
        }
        if (vendaProduto.getVenda().getId() <= 0 || vendaProduto.getProduto().getId() <= 0) {
            System.out.println("IDs de venda e produto inválidos!");
            return false;
        }
        if (vendaProduto.getQuantidade() <= 0) {
            System.out.println("Quantidade deve ser maior que zero!");
            return false;
        }
        if (vendaProduto.getPreco_unit() <= 0) {
            System.out.println("Preço unitário deve ser maior que zero!");
            return false;
        }

        return vendaProdutoDAO.salvar(vendaProduto, conn);
    }

    public boolean alterar(VendaProdutoModel vendaProduto, Connection conn) {
        if (vendaProduto.getId() <= 0) {
            System.out.println("ID inválido!");
            return false;
        }

        return vendaProdutoDAO.alterar(vendaProduto, conn);
    }

    public boolean excluir(int id, Connection conn) {
        if (id <= 0) {
            System.out.println("ID inválido!");
            return false;
        }

        return vendaProdutoDAO.excluir(id, conn);
    }

    public VendaProdutoModel pesquisar(int id, Connection conn) {
        if (id <= 0) {
            System.out.println("ID inválido!");
            return null;
        }

        VendaProdutoModel vendaProduto = vendaProdutoDAO.pesquisar(id, conn);
        if (vendaProduto == null) {
            System.out.println("VendaProduto não encontrado!");
        }

        return vendaProduto;
    }
}