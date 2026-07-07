package vendas.dao;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Session;

import vendas.model.FinanceiroParcela;

public class FinanceiroParcelaDAO extends GenericDAO<FinanceiroParcela> {

    private static final Logger logger = Logger.getLogger(FinanceiroParcelaDAO.class);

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

            List<FinanceiroParcela> resultado = query.list();
            logger.info("Busca de parcelas para relatorio retornou " + resultado.size() + " registros");
            return resultado;
        } catch (Exception e) {
            logger.error("Erro ao buscar parcelas para relatorio", e);
            return new ArrayList<>();
        }
    }
}