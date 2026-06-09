package controller;

import dao.UsuarioDAO;

public class LoginController {

    private UsuarioDAO usuarioDAO;

    public LoginController() {
        usuarioDAO = new UsuarioDAO();
    }

    public UsuarioDAO.LoginResult validarLogin(
            String usuario,
            String password) {

        return usuarioDAO.login(
                usuario,
                password);
    }
}