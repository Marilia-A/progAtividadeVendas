package vendas.dao;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.hibernate.Session;

import vendas.model.FinanceiroParcela;

public class FinanceiroParcelaDAO extends GenericDAO<FinanceiroParcela> {

    public FinanceiroParcelaDAO() {
        super(FinanceiroParcela.class);
    }

    public List<FinanceiroParcela> buscarParaRelatorio(Date dataInicio, Date dataFim) {
        try (Session session = Conexao.getSessionFactory().openSession()) {
            StringBuilder hql = new StringBuilder("select p from FinanceiroParcela p where 1=1");
            if (dataInicio != null) hql.append(" and p.dataVencimento >= :dataInicio");
            if (dataFim != null) hql.append(" and p.dataVencimento <= :dataFim");

            var query = session.createQuery(hql.toString(), FinanceiroParcela.class);
            if (dataInicio != null) query.setParameter("dataInicio", dataInicio);
            if (dataFim != null) query.setParameter("dataFim", dataFim);

            return query.list();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }
}