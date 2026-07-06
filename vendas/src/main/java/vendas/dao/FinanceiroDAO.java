package vendas.dao;

import vendas.model.Financeiro;

public class FinanceiroDAO extends GenericDAO<Financeiro> {

    public FinanceiroDAO() {
        super(Financeiro.class);
    }
}