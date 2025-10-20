package dao;

import model.Usuario;
import java.sql.SQLException;
import java.util.List;

public interface IUsuarioDAO {
    Usuario inserirUsuario(Usuario usuario) throws SQLException;
    Usuario buscarPorLogin(String login) throws SQLException;
    List<Usuario> getUsuarios() throws SQLException;
    void atualizarUsuario(Usuario usuario) throws SQLException;
    void deletarUsuario(int id) throws SQLException;
}
