package vendas.dao;

import org.hibernate.Session;
import vendas.model.Fornecedor;

import java.util.List;

public class FornecedorDAO extends GenericDAO<Fornecedor> {

    public FornecedorDAO() {
        super(Fornecedor.class);
    }

    public Fornecedor buscarPorCnpj(String cnpj) {
        try (Session session = Conexao.getSessionFactory().openSession()) {
            List<Fornecedor> lista = session.createQuery(
                    "from Fornecedor where cnpj = :cnpj", Fornecedor.class)
                    .setParameter("cnpj", cnpj)
                    .list();
            return lista.isEmpty() ? null : lista.get(0);
        } catch (Exception e) {
            return null;
        }
    }
}