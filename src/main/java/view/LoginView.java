package view;

import dao.UsuarioDAO;
import util.LoggerUtil;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.prefs.Preferences;

public class LoginView extends JFrame {

    // =========================
    // COMPONENTES
    // =========================

    private final JComboBox<String> cboUsuario =
            new JComboBox<>();

    private final JPasswordField txtPass =
            new JPasswordField(18);

    private final JCheckBox chkRecordar =
            new JCheckBox("Recordar inicio de sesión");

    // =========================
    // PREFERENCIAS
    // =========================

    private final Preferences preferencias =
            Preferences.userNodeForPackage(
                    LoginView.class
            );

    private static final String CLAVE_LISTA_USUARIOS =
            "usuarios_guardados";

    private static final String PREFIJO_PASSWORD =
            "password_";

    public LoginView() {

        setTitle(
                "Tiendas Mass - Iniciar sesión"
        );

        setSize(
                500,
                430
        );

        setLocationRelativeTo(
                null
        );

        setDefaultCloseOperation(
                EXIT_ON_CLOSE
        );

        setResizable(
                false
        );

        // =========================
        // PANEL PRINCIPAL
        // =========================

        JPanel root =
                new JPanel(
                        new BorderLayout()
                );

        root.setBackground(
                new Color(
                        248,
                        249,
                        250
                )
        );

        // =========================
        // ENCABEZADO
        // =========================

        JPanel header =
                new JPanel();

        header.setLayout(
                new BoxLayout(
                        header,
                        BoxLayout.Y_AXIS
                )
        );

        header.setBackground(
                new Color(
                        255,
                        214,
                        0
                )
        );

        header.setBorder(
                new EmptyBorder(
                        25,
                        20,
                        25,
                        20
                )
        );

        JLabel lblTitulo =
                new JLabel(
                        "TIENDAS MASS"
                );

        lblTitulo.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        27
                )
        );

        lblTitulo.setForeground(
                new Color(
                        30,
                        30,
                        30
                )
        );

        lblTitulo.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        JLabel lblSubtitulo =
                new JLabel(
                        "Sistema de Inventario y Ventas"
                );

        lblSubtitulo.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        14
                )
        );

        lblSubtitulo.setForeground(
                new Color(
                        70,
                        70,
                        70
                )
        );

        lblSubtitulo.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        header.add(
                lblTitulo
        );

        header.add(
                Box.createVerticalStrut(
                        5
                )
        );

        header.add(
                lblSubtitulo
        );

        root.add(
                header,
                BorderLayout.NORTH
        );

        // =========================
        // FORMULARIO
        // =========================

        JPanel center =
                new JPanel(
                        new GridBagLayout()
                );

        center.setBackground(
                Color.WHITE
        );

        center.setBorder(
                new EmptyBorder(
                        20,
                        40,
                        15,
                        40
                )
        );

        GridBagConstraints c =
                new GridBagConstraints();

        c.insets =
                new Insets(
                        6,
                        6,
                        6,
                        6
                );

        c.fill =
                GridBagConstraints.HORIZONTAL;

        // =========================
        // USUARIO
        // =========================

        JLabel lblUsuario =
                new JLabel(
                        "Usuario"
                );

        lblUsuario.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        13
                )
        );

        c.gridx = 0;
        c.gridy = 0;
        c.gridwidth = 2;

        center.add(
                lblUsuario,
                c
        );

        // El ComboBox es editable para permitir
        // escribir usuarios nuevos
        cboUsuario.setEditable(
                true
        );

        cboUsuario.setPreferredSize(
                new Dimension(
                        250,
                        32
                )
        );

        // Cuando seleccionamos un usuario
        // cargamos su contraseña
        cboUsuario.addActionListener(
                e -> cargarPasswordUsuarioSeleccionado()
        );

        c.gridy = 1;

        center.add(
                cboUsuario,
                c
        );

        // =========================
        // CONTRASEÑA
        // =========================

        JLabel lblPassword =
                new JLabel(
                        "Contraseña"
                );

        lblPassword.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        13
                )
        );

        c.gridy = 2;

        center.add(
                lblPassword,
                c
        );

        c.gridy = 3;

        center.add(
                txtPass,
                c
        );

        // =========================
        // RECORDAR
        // =========================

        chkRecordar.setBackground(
                Color.WHITE
        );

        chkRecordar.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        12
                )
        );

        chkRecordar.setFocusPainted(
                false
        );

        c.gridy = 4;

        center.add(
                chkRecordar,
                c
        );

        // =========================
        // BOTONES
        // =========================

        JPanel panelBotones =
                new JPanel(
                        new GridLayout(
                                1,
                                2,
                                10,
                                0
                        )
                );

        panelBotones.setOpaque(
                false
        );

        // =========================
        // BOTÓN OLVIDAR
        // =========================

        JButton btnOlvidar =
                new JButton(
                        "Olvidar usuario"
                );

        btnOlvidar.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        12
                )
        );

        btnOlvidar.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );

        btnOlvidar.setFocusPainted(
                false
        );

        btnOlvidar.addActionListener(
                e -> olvidarUsuario()
        );

        // =========================
        // BOTÓN INGRESAR
        // =========================

        JButton btnIngresar =
                new JButton(
                        "Ingresar"
                );

        btnIngresar.setBackground(
                new Color(
                        255,
                        214,
                        0
                )
        );

        btnIngresar.setForeground(
                new Color(
                        30,
                        30,
                        30
                )
        );

        btnIngresar.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        14
                )
        );

        btnIngresar.setFocusPainted(
                false
        );

        btnIngresar.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );

        btnIngresar.putClientProperty(
                "JButton.buttonType",
                "roundRect"
        );

        btnIngresar.addActionListener(
                e -> doLogin()
        );

        panelBotones.add(
                btnOlvidar
        );

        panelBotones.add(
                btnIngresar
        );

        c.gridy = 5;

        c.insets =
                new Insets(
                        15,
                        6,
                        6,
                        6
                );

        center.add(
                panelBotones,
                c
        );

        root.add(
                center,
                BorderLayout.CENTER
        );

        // =========================
        // PIE DE PÁGINA
        // =========================

        JPanel footer =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.CENTER
                        )
                );

        footer.setBackground(
                new Color(
                        248,
                        249,
                        250
                )
        );

        JLabel hint =
                new JLabel(
                        "Seleccione un usuario guardado o escriba uno nuevo"
                );

        hint.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        11
                )
        );

        hint.setForeground(
                Color.GRAY
        );

        footer.add(
                hint
        );

        root.add(
                footer,
                BorderLayout.SOUTH
        );

        setContentPane(
                root
        );

        // =========================
        // CARGAR USUARIOS GUARDADOS
        // =========================

        cargarUsuariosGuardados();

        // ENTER = INGRESAR
        getRootPane()
                .setDefaultButton(
                        btnIngresar
                );
    }

    // =========================
    // OBTENER USUARIO ESCRITO
    // =========================

    private String obtenerUsuario() {

        Object item =
                cboUsuario
                        .getEditor()
                        .getItem();

        if (item == null) {

            return "";
        }

        return item
                .toString()
                .trim();
    }

    // =========================
    // CARGAR USUARIOS GUARDADOS
    // =========================

    private void cargarUsuariosGuardados() {

        cboUsuario.removeAllItems();

        String usuarios =
                preferencias.get(
                        CLAVE_LISTA_USUARIOS,
                        ""
                );

        if (!usuarios.isEmpty()) {

            String[] lista =
                    usuarios.split(
                            ";"
                    );

            for (String usuario :
                    lista) {

                if (!usuario
                        .trim()
                        .isEmpty()) {

                    cboUsuario.addItem(
                            usuario.trim()
                    );
                }
            }
        }

        // Si existen usuarios guardados
        if (cboUsuario.getItemCount()
                > 0) {

            cboUsuario.setSelectedIndex(
                    0
            );

            chkRecordar.setSelected(
                    true
            );

            cargarPasswordUsuarioSeleccionado();

            SwingUtilities.invokeLater(
                    () ->
                            txtPass.requestFocusInWindow()
            );

        } else {

            chkRecordar.setSelected(
                    false
            );

            cboUsuario.setSelectedItem(
                    ""
            );

            SwingUtilities.invokeLater(
                    () ->
                            cboUsuario.requestFocusInWindow()
            );
        }
    }

    // =========================
    // CARGAR CONTRASEÑA
    // =========================

    private void cargarPasswordUsuarioSeleccionado() {

        String usuario =
                obtenerUsuario();

        if (usuario.isEmpty()) {

            txtPass.setText(
                    ""
            );

            return;
        }

        String password =
                preferencias.get(
                        PREFIJO_PASSWORD
                        + usuario.toLowerCase(),
                        ""
                );

        txtPass.setText(
                password
        );

        chkRecordar.setSelected(
                !password.isEmpty()
        );
    }

    // =========================
    // GUARDAR CREDENCIALES
    // =========================

    private void guardarCredenciales(
            String usuario,
            String password
    ) {

        if (!chkRecordar
                .isSelected()) {

            return;
        }

        String usuariosGuardados =
                preferencias.get(
                        CLAVE_LISTA_USUARIOS,
                        ""
                );

        boolean existe =
                false;

        if (!usuariosGuardados
                .isEmpty()) {

            String[] lista =
                    usuariosGuardados.split(
                            ";"
                    );

            for (String u :
                    lista) {

                if (u.equalsIgnoreCase(
                        usuario
                )) {

                    existe =
                            true;

                    break;
                }
            }
        }

        // Si el usuario todavía no está
        // guardado, lo agregamos
        if (!existe) {

            if (usuariosGuardados
                    .isEmpty()) {

                usuariosGuardados =
                        usuario;

            } else {

                usuariosGuardados =
                        usuariosGuardados
                        + ";"
                        + usuario;
            }

            preferencias.put(
                    CLAVE_LISTA_USUARIOS,
                    usuariosGuardados
            );
        }

        // Guardar contraseña
        preferencias.put(
                PREFIJO_PASSWORD
                + usuario.toLowerCase(),
                password
        );
    }

    // =========================
    // OLVIDAR USUARIO
    // =========================

    private void olvidarUsuario() {

        String usuario =
                obtenerUsuario();

        if (usuario.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Seleccione un usuario guardado."
            );

            return;
        }

        int respuesta =
                JOptionPane.showConfirmDialog(
                        this,
                        "¿Desea eliminar las credenciales guardadas de "
                        + usuario
                        + "?",
                        "Olvidar usuario",
                        JOptionPane.YES_NO_OPTION
                );

        if (respuesta
                != JOptionPane.YES_OPTION) {

            return;
        }

        String usuariosGuardados =
                preferencias.get(
                        CLAVE_LISTA_USUARIOS,
                        ""
                );

        StringBuilder nuevaLista =
                new StringBuilder();

        if (!usuariosGuardados
                .isEmpty()) {

            String[] lista =
                    usuariosGuardados.split(
                            ";"
                    );

            for (String u :
                    lista) {

                if (!u.equalsIgnoreCase(
                        usuario
                )) {

                    if (nuevaLista.length()
                            > 0) {

                        nuevaLista.append(
                                ";"
                        );
                    }

                    nuevaLista.append(
                            u
                    );
                }
            }
        }

        preferencias.put(
                CLAVE_LISTA_USUARIOS,
                nuevaLista.toString()
        );

        // Eliminar contraseña guardada
        preferencias.remove(
                PREFIJO_PASSWORD
                + usuario.toLowerCase()
        );

        txtPass.setText(
                ""
        );

        // Volver a cargar la lista
        cargarUsuariosGuardados();

        JOptionPane.showMessageDialog(
                this,
                "Usuario eliminado de la lista de credenciales guardadas."
        );
    }

    // =========================
    // LOGIN
    // =========================

    private void doLogin() {

        String u =
                obtenerUsuario();

        String p =
                new String(
                        txtPass
                                .getPassword()
                );

        // =========================
        // VALIDACIÓN
        // =========================

        if (u.isEmpty()
                || p.isEmpty()) {

            LoggerUtil.LOGGER.warn(
                    "Intento de inicio de sesión con campos vacíos"
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Complete usuario y contraseña."
            );

            return;
        }

        UsuarioDAO dao =
                new UsuarioDAO();

        UsuarioDAO.LoginResult r =
                dao.login(
                        u,
                        p
                );

        // =========================
        // LOGIN INCORRECTO
        // =========================

        if (!r.ok) {

            LoggerUtil.LOGGER.warn(
                    "Intento de inicio de sesión fallido para usuario: {}",
                    u
            );

            JOptionPane.showMessageDialog(
                    this,
                    r.mensaje
            );

            txtPass.setText(
                    ""
            );

            txtPass.requestFocus();

            return;
        }

        // =========================
        // GUARDAR CREDENCIALES
        // =========================

        guardarCredenciales(
                r.usuario,
                p
        );

        // =========================
        // LOG
        // =========================

        LoggerUtil.LOGGER.info(
                "Inicio de sesión exitoso. Usuario: {} | Rol: {}",
                r.usuario,
                r.rol
        );

        // =========================
        // ABRIR MENÚ
        // =========================

        new MenuView(
                r.idUsuario,
                r.usuario,
                r.rol
        ).setVisible(
                true
        );

        dispose();
    }
}