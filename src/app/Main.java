package app;

import dao.UsuarioDAO;
import storage.Store;
import view.LoginView;

public class Main {
    public static void main(String[] args) {
        Store.init();
        new UsuarioDAO().ensureAdmin();
        javax.swing.SwingUtilities.invokeLater(() -> new LoginView().setVisible(true));
    }
}
