package vendas.dao;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.hibernate.Session;

import vendas.model.Venda;

public class VendaDAO extends GenericDAO<Venda> {

    public VendaDAO() {
        super(Venda.class);
    }

    public long contarVendasPorCpfNoMes(String cpf, Date dataVenda) {
        Calendar inicio = Calendar.getInstance();
        inicio.setTime(dataVenda);
        inicio.set(Calendar.DAY_OF_MONTH, 1);
        inicio.set(Calendar.HOUR_OF_DAY, 0);
        inicio.set(Calendar.MINUTE, 0);
        inicio.set(Calendar.SECOND, 0);

        Calendar fim = (Calendar) inicio.clone();
        fim.add(Calendar.MONTH, 1);

        try (Session session = Conexao.getSessionFactory().openSession()) {
            Long total = session.createQuery(
                    "select count(v) from Venda v where v.cliente.cpf = :cpf and v.dataVenda >= :inicio and v.dataVenda < :fim",
                    Long.class)
                    .setParameter("cpf", cpf)
                    .setParameter("inicio", inicio.getTime())
                    .setParameter("fim", fim.getTime())
                    .uniqueResult();
            return total == null ? 0 : total;
        } catch (Exception e) {
            return 0;
        }
    }

    public List<Venda> buscarParaRelatorio(Date dataInicio, Date dataFim, String clienteNome) {
        try (Session session = Conexao.getSessionFactory().openSession()) {
            StringBuilder hql = new StringBuilder("select distinct v from Venda v left join fetch v.itens where 1=1");
            if (dataInicio != null) hql.append(" and v.dataVenda >= :dataInicio");
            if (dataFim != null) hql.append(" and v.dataVenda <= :dataFim");
            if (clienteNome != null && !clienteNome.trim().isEmpty()) hql.append(" and v.cliente.nome like :clienteNome");

            var query = session.createQuery(hql.toString(), Venda.class);
            if (dataInicio != null) query.setParameter("dataInicio", dataInicio);
            if (dataFim != null) query.setParameter("dataFim", dataFim);
            if (clienteNome != null && !clienteNome.trim().isEmpty()) query.setParameter("clienteNome", "%" + clienteNome + "%");

            return query.list();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }
}