package vendas.dao;

import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Session;

import vendas.model.Cliente;

public class ClienteDAO extends GenericDAO<Cliente> {

    private static final Logger logger = Logger.getLogger(ClienteDAO.class);

    public ClienteDAO() {
        super(Cliente.class);
    }

    public Cliente buscarPorCpf(String cpf) {
        try (Session session = Conexao.getSessionFactory().openSession()) {
            List<Cliente> lista = session.createQuery(
                    "from Cliente where cpf = :cpf", Cliente.class)
                    .setParameter("cpf", cpf)
                    .list();
            logger.info("Busca por CPF " + cpf + ": " + (lista.isEmpty() ? "não encontrado" : "encontrado"));
            return lista.isEmpty() ? null : lista.get(0);
        } catch (Exception e) {
            logger.error("Erro ao buscar cliente por CPF", e);
            return null;
        }
    }
}