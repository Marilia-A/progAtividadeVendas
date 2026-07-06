package vendas.dao;

import vendas.model.VendaProduto;

public class VendaProdutoDAO extends GenericDAO<VendaProduto> {

    public VendaProdutoDAO() {
        super(VendaProduto.class);
    }
}