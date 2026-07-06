package vendas.controller;

import java.util.List;

import vendas.dao.VendaProdutoDAO;
import vendas.model.VendaProduto;

public class VendaProdutoController {

    private final VendaProdutoDAO dao = new VendaProdutoDAO();

    public boolean salvar(VendaProduto vendaProduto) {
        if (vendaProduto.getVenda() == null || vendaProduto.getProduto() == null) {
            return false;
        }
        if (vendaProduto.getQuantidade() <= 0) {
            return false;
        }
        return dao.salvar(vendaProduto);
    }

    public boolean alterar(VendaProduto vendaProduto) {
        return dao.alterar(vendaProduto);
    }

    public boolean excluir(VendaProduto vendaProduto) {
        return dao.excluir(vendaProduto);
    }

    public VendaProduto buscarPorId(int id) {
        return dao.buscarPorId(id);
    }

    public List<VendaProduto> listarTodos() {
        return dao.listarTodos();
    }
}