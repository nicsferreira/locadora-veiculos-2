package test;

import model.Usuario;
import service.UsuarioService;

public class TestUsuarioMain {
    public static void main(String[] args) throws Exception {
        UsuarioService us = new UsuarioService();
        Usuario novo = new Usuario("Administrador", "admin", "admin123", "ADMIN");
        try {
            novo = us.criarUsuario(novo);
            System.out.println("Usuário criado com ID: " + novo.getId());
        } catch (Exception e) {
            System.out.println("Erro ao criar usuario (talvez já exista): " + e.getMessage());
        }

        model.Usuario logado = us.login("admin", "admin123");
        System.out.println("Usuário logado: " + logado);
    }
}
