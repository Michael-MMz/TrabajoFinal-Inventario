package app;

import com.formdev.flatlaf.FlatLightLaf;
import dao.UsuarioDAO;
import storage.Store;
import util.LoggerUtil;
import view.LoginView;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {

    public static void main(String[] args) {

        // Activar diseño moderno FlatLaf
        try {
            UIManager.setLookAndFeel(new FlatLightLaf());
        } catch (Exception e) {
            System.err.println("No se pudo cargar FlatLaf: " + e.getMessage());
        }

        LoggerUtil.LOGGER.info("Sistema iniciado correctamente");

        // Inicializar almacenamiento
        Store.init();

        // Crear usuarios del sistema si no existen
        new UsuarioDAO().ensureAdmin();

        // Iniciar interfaz gráfica
        SwingUtilities.invokeLater(() -> {
            new LoginView().setVisible(true);
        });
    }
}