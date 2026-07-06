package vendas.dao;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.hibernate.Session;

import vendas.model.Compra;

public class CompraDAO extends GenericDAO<Compra> {

    public CompraDAO() {
        super(Compra.class);
    }

    public List<Compra> buscarParaRelatorio(Date dataInicio, Date dataFim, String fornecedorNome) {
        try (Session session = Conexao.getSessionFactory().openSession()) {
            StringBuilder hql = new StringBuilder("select distinct c from Compra c left join fetch c.itens where 1=1");
            if (dataInicio != null) hql.append(" and c.dataCompra >= :dataInicio");
            if (dataFim != null) hql.append(" and c.dataCompra <= :dataFim");
            if (fornecedorNome != null && !fornecedorNome.trim().isEmpty()) hql.append(" and c.fornecedor.nomeFantasia like :fornecedorNome");

            var query = session.createQuery(hql.toString(), Compra.class);
            if (dataInicio != null) query.setParameter("dataInicio", dataInicio);
            if (dataFim != null) query.setParameter("dataFim", dataFim);
            if (fornecedorNome != null && !fornecedorNome.trim().isEmpty()) query.setParameter("fornecedorNome", "%" + fornecedorNome + "%");

            return query.list();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }
}