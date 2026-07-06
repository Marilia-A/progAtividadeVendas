package vendas.controller;

import vendas.dao.UsuarioDAO;
import vendas.model.Usuario;
import org.apache.log4j.Logger;

import java.util.List;

public class UsuarioController {

    private static final Logger logger = Logger.getLogger(UsuarioController.class);
    private final UsuarioDAO dao = new UsuarioDAO();

    public boolean salvar(Usuario usuario) {
        if (usuario.getLogin() == null || usuario.getLogin().trim().isEmpty()) {
            return false;
        }
        if (usuario.getSenha() == null || usuario.getSenha().trim().isEmpty()) {
            return false;
        }
        if (dao.buscarPorLogin(usuario.getLogin()) != null) {
            logger.warn("Login já cadastrado: " + usuario.getLogin());
            return false;
        }
        return dao.salvar(usuario);
    }

    public Usuario autenticar(String login, String senha) {
        Usuario usuario = dao.buscarPorLogin(login);
        if (usuario != null && usuario.getSenha().equals(senha)) {
            logger.info("Login autenticado: " + login);
            return usuario;
        }
        logger.warn("Falha de autenticação para login: " + login);
        return null;
    }

    public boolean alterar(Usuario usuario) {
        return dao.alterar(usuario);
    }

    public boolean excluir(Usuario usuario) {
        return dao.excluir(usuario);
    }

    public Usuario buscarPorId(int id) {
        return dao.buscarPorId(id);
    }

    public List<Usuario> listarTodos() {
        return dao.listarTodos();
    }
}