package app;

import dao.UsuarioDAO;
import storage.Store;
import util.LoggerUtil;
import view.LoginView;

public class Main {
    public static void main(String[] args) {
        LoggerUtil.LOGGER.info("Sistema iniciado correctamente");
        Store.init();
        new UsuarioDAO().ensureAdmin();
        javax.swing.SwingUtilities.invokeLater(() -> new LoginView().setVisible(true));
    }
}
