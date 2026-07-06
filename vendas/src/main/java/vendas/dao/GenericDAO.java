package vendas.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.apache.log4j.Logger;

import java.util.List;

public class GenericDAO<T> {

    private static final Logger logger = Logger.getLogger(GenericDAO.class);
    private final Class<T> classe;

    public GenericDAO(Class<T> classe) {
        this.classe = classe;
    }

    public boolean salvar(T objeto) {
        Transaction tx = null;
        try (Session session = Conexao.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.persist(objeto);
            tx.commit();
            logger.info("Salvo: " + objeto);
            return true;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            logger.error("Erro ao salvar " + classe.getSimpleName(), e);
            return false;
        }
    }

    public boolean alterar(T objeto) {
        Transaction tx = null;
        try (Session session = Conexao.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.merge(objeto);
            tx.commit();
            logger.info("Alterado: " + objeto);
            return true;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            logger.error("Erro ao alterar " + classe.getSimpleName(), e);
            return false;
        }
    }

    public boolean excluir(T objeto) {
        Transaction tx = null;
        try (Session session = Conexao.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            T managed = session.contains(objeto) ? objeto : session.merge(objeto);
            session.remove(managed);
            tx.commit();
            logger.info("Excluído: " + objeto);
            return true;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            logger.error("Erro ao excluir " + classe.getSimpleName(), e);
            return false;
        }
    }

    public T buscarPorId(int id) {
        try (Session session = Conexao.getSessionFactory().openSession()) {
            T obj = session.get(classe, id);
            logger.info("Busca por id " + id + ": " + obj);
            return obj;
        } catch (Exception e) {
            logger.error("Erro ao buscar " + classe.getSimpleName() + " por id", e);
            return null;
        }
    }

    @SuppressWarnings("unchecked")
    public List<T> listarTodos() {
        try (Session session = Conexao.getSessionFactory().openSession()) {
            List<T> lista = session.createQuery("from " + classe.getSimpleName()).list();
            logger.info("Listagem de " + classe.getSimpleName() + ": " + lista.size() + " registros");
            return lista;
        } catch (Exception e) {
            logger.error("Erro ao listar " + classe.getSimpleName(), e);
            return null;
        }
    }
}