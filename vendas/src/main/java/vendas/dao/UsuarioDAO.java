package vendas.dao;

import org.hibernate.Session;
import vendas.model.Usuario;

import java.util.List;

public class UsuarioDAO extends GenericDAO<Usuario> {

    public UsuarioDAO() {
        super(Usuario.class);
    }

    public Usuario buscarPorLogin(String login) {
        try (Session session = Conexao.getSessionFactory().openSession()) {
            List<Usuario> lista = session.createQuery(
                    "from Usuario where login = :login", Usuario.class)
                    .setParameter("login", login)
                    .list();
            return lista.isEmpty() ? null : lista.get(0);
        } catch (Exception e) {
            return null;
        }
    }
}