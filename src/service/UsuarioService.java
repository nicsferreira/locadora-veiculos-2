package service;

import dao.IUsuarioDAO;
import dao.UsuarioDAO;
import model.Usuario;

import java.sql.SQLException;

public class UsuarioService {

    private final IUsuarioDAO usuarioDAO;

    public UsuarioService() {
        this.usuarioDAO = new UsuarioDAO();
    }

    public UsuarioService(IUsuarioDAO dao) {
        this.usuarioDAO = dao;
    }

    public Usuario login(String login, String senha) throws SQLException {
        if (login == null || login.isBlank()) {
            throw new IllegalArgumentException("Login é obrigatório");
        }
        if (senha == null) senha = "";

        Usuario u = usuarioDAO.buscarPorLogin(login);
        if (u != null && senha.equals(u.getSenha())) {
            return u;
        } else {
            return null;
        }
    }

    public Usuario criarUsuario(Usuario usuario) throws SQLException {
        return usuarioDAO.inserirUsuario(usuario);
    }
}
