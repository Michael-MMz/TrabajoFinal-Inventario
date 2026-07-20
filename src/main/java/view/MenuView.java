package view;

import dao.ProductoDAO;
import dao.ReclamoDAO;
import dao.ReporteDAO;
import model.Producto;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;

public class MenuView extends JFrame {

    private final int idUsuario;
    private final String usuario;
    private final String rol;

    private final ProductoDAO productoDAO =
            new ProductoDAO();

    private final ReporteDAO reporteDAO =
            new ReporteDAO();

    private final ReclamoDAO reclamoDAO =
            new ReclamoDAO();

    // =========================
    // VALORES DEL DASHBOARD
    // =========================
    private final JLabel lblVentas =
            new JLabel("0");

    private final JLabel lblTotal =
            new JLabel("S/ 0.00");

    private final JLabel lblStockBajo =
            new JLabel("0");

    private final JLabel lblReclamos =
            new JLabel("0");

    private JButton btnInventario;

    public MenuView(
            int idUsuario,
            String usuario,
            String rol
    ) {

        this.idUsuario = idUsuario;
        this.usuario = usuario;
        this.rol = rol;

        setTitle(
                "Tiendas Mass - Panel Principal"
        );

        setSize(
                1050,
                720
        );

        setLocationRelativeTo(null);

        setDefaultCloseOperation(
                EXIT_ON_CLOSE
        );

        setResizable(false);

        // =========================
        // PANEL PRINCIPAL
        // =========================
        JPanel root =
                new JPanel(
                        new BorderLayout(
                                20,
                                20
                        )
                );

        root.setBorder(
                new EmptyBorder(
                        0,
                        30,
                        20,
                        30
                )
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
        JPanel headerPanel =
                new JPanel(
                        new BorderLayout(
                                10,
                                5
                        )
                );

        headerPanel.setBorder(
                new EmptyBorder(
                        18,
                        25,
                        18,
                        25
                )
        );

        headerPanel.setBackground(
                new Color(
                        255,
                        214,
                        0
                )
        );

        // =========================
        // ENCABEZADO IZQUIERDO
        // =========================
        JPanel titlePanel =
                new JPanel();

        titlePanel.setLayout(
                new BoxLayout(
                        titlePanel,
                        BoxLayout.Y_AXIS
                )
        );

        titlePanel.setOpaque(false);

        JLabel lblTitulo =
                new JLabel(
                        "Sistema de Inventario y Ventas"
                );

        lblTitulo.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        25
                )
        );

        lblTitulo.setForeground(
                new Color(
                        30,
                        30,
                        30
                )
        );

        JLabel lblSubtitulo =
                new JLabel(
                        "Dashboard principal - Tiendas Mass"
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

        titlePanel.add(
                lblTitulo
        );

        titlePanel.add(
                Box.createVerticalStrut(
                        4
                )
        );

        titlePanel.add(
                lblSubtitulo
        );

        // =========================
        // INFORMACIÓN DEL USUARIO
        // =========================
        JPanel usuarioPanel =
                new JPanel();

        usuarioPanel.setLayout(
                new BoxLayout(
                        usuarioPanel,
                        BoxLayout.Y_AXIS
                )
        );

        usuarioPanel.setOpaque(false);

        JLabel lblUsuario =
                new JLabel(
                        "Usuario: "
                        + usuario
                );

        lblUsuario.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        14
                )
        );

        lblUsuario.setAlignmentX(
                Component.RIGHT_ALIGNMENT
        );

        JLabel lblRol =
                new JLabel(
                        "Rol: "
                        + rol
                );

        lblRol.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        13
                )
        );

        lblRol.setAlignmentX(
                Component.RIGHT_ALIGNMENT
        );

        usuarioPanel.add(
                lblUsuario
        );

        usuarioPanel.add(
                Box.createVerticalStrut(
                        3
                )
        );

        usuarioPanel.add(
                lblRol
        );

        headerPanel.add(
                titlePanel,
                BorderLayout.WEST
        );

        headerPanel.add(
                usuarioPanel,
                BorderLayout.EAST
        );

        root.add(
                headerPanel,
                BorderLayout.NORTH
        );

        // =========================
        // PANEL CENTRAL
        // =========================
        JPanel centerPanel =
                new JPanel();

        centerPanel.setLayout(
                new BoxLayout(
                        centerPanel,
                        BoxLayout.Y_AXIS
                )
        );

        centerPanel.setOpaque(false);

        // =========================
        // TÍTULO DEL DASHBOARD
        // =========================
        JPanel dashboardTitulo =
                new JPanel(
                        new BorderLayout()
                );

        dashboardTitulo.setOpaque(false);

        JLabel lblResumen =
                new JLabel(
                        "Resumen del sistema"
                );

        lblResumen.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        17
                )
        );

        JButton btnActualizar =
                new JButton(
                        "Actualizar"
                );

        btnActualizar.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );

        btnActualizar.addActionListener(
                e -> actualizarDashboard()
        );

        dashboardTitulo.add(
                lblResumen,
                BorderLayout.WEST
        );

        dashboardTitulo.add(
                btnActualizar,
                BorderLayout.EAST
        );

        centerPanel.add(
                dashboardTitulo
        );

        centerPanel.add(
                Box.createVerticalStrut(
                        10
                )
        );

        // =========================
        // TARJETAS DEL DASHBOARD
        // =========================
        JPanel cards =
                new JPanel(
                        new GridLayout(
                                1,
                                4,
                                12,
                                0
                        )
                );

        cards.setOpaque(false);

        cards.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        115
                )
        );

        // =========================
        // TARJETA VENTAS
        // =========================
        JPanel cardVentas =
                crearTarjeta(
                        "Ventas registradas",
                        lblVentas,
                        new Color(
                                210,
                                240,
                                220
                        )
                );

        cards.add(
                cardVentas
        );

        // =========================
        // TARJETA TOTAL VENDIDO
        // =========================
        JPanel cardTotal =
                crearTarjeta(
                        "Total vendido",
                        lblTotal,
                        new Color(
                                190,
                                225,
                                255
                        )
                );

        cards.add(
                cardTotal
        );

        // =========================
        // TARJETA STOCK BAJO
        // =========================
        JPanel cardStockBajo =
                crearTarjeta(
                        "Stock bajo",
                        lblStockBajo,
                        new Color(
                                255,
                                220,
                                190
                        )
                );

        cardStockBajo.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );

        cardStockBajo.setToolTipText(
                "Haz clic para ver los productos con stock bajo"
        );

        cardStockBajo.addMouseListener(
                new java.awt.event.MouseAdapter() {

                    @Override
                    public void mouseClicked(
                            java.awt.event.MouseEvent e
                    ) {

                        new StockBajoView()
                                .setVisible(true);
                    }
                }
        );

        cards.add(
                cardStockBajo
        );

        // =========================
        // TARJETA RECLAMOS
        // =========================
        JPanel cardReclamos =
                crearTarjeta(
                        "Reclamos pendientes",
                        lblReclamos,
                        new Color(
                                230,
                                210,
                                245
                        )
                );

        cards.add(
                cardReclamos
        );

        centerPanel.add(
                cards
        );

        centerPanel.add(
                Box.createVerticalStrut(
                        20
                )
        );

        // =========================
        // TÍTULO MÓDULOS
        // =========================
        JLabel lblModulos =
                new JLabel(
                        "Módulos del sistema"
                );

        lblModulos.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        17
                )
        );

        lblModulos.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        centerPanel.add(
                lblModulos
        );

        centerPanel.add(
                Box.createVerticalStrut(
                        10
                )
        );

        // =========================
        // BOTONES DEL MENÚ
        // =========================
        JPanel grid =
                new JPanel(
                        new GridLayout(
                                2,
                                3,
                                15,
                                15
                        )
                );

        grid.setOpaque(false);

        grid.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        230
                )
        );

        JButton btnVentas =
                crearBoton(
                        "🛒 Ventas",
                        "Registrar nuevas ventas",
                        new Color(
                                255,
                                235,
                                140
                        )
                );

        JButton btnProductos =
                crearBoton(
                        "📦 Productos",
                        "Gestionar productos",
                        new Color(
                                255,
                                205,
                                150
                        )
                );

        JButton btnClientes =
                crearBoton(
                        "👥 Clientes",
                        "Administrar clientes",
                        new Color(
                                190,
                                220,
                                255
                        )
                );

        btnInventario =
                crearBoton(
                        "📋 Inventario",
                        "Registrar ingreso de productos",
                        new Color(
                                190,
                                235,
                                200
                        )
                );

        JButton btnReclamos =
                crearBoton(
                        "📝 Reclamos",
                        "Gestionar reclamos",
                        new Color(
                                225,
                                205,
                                245
                        )
                );

        JButton btnReportes =
                crearBoton(
                        "📊 Reportes",
                        "Consultar ventas e información",
                        new Color(
                                185,
                                230,
                                240
                        )
                );

        // =========================
        // EVENTOS DE LOS MÓDULOS
        // =========================
        btnVentas.addActionListener(
                e -> new VentasView(
                        idUsuario
                ).setVisible(true)
        );

        btnProductos.addActionListener(
                e -> new ProductosView()
                        .setVisible(true)
        );

        btnClientes.addActionListener(
                e -> new ClientesView()
                        .setVisible(true)
        );

        btnInventario.addActionListener(
                e -> new InventarioIngresoView()
                        .setVisible(true)
        );

        btnReclamos.addActionListener(
                e -> new ReclamosView()
                        .setVisible(true)
        );

        btnReportes.addActionListener(
                e -> new ReportesView()
                        .setVisible(true)
        );

        // =========================
        // CONTROL DE ROLES
        // =========================
        if ("CAJERO".equalsIgnoreCase(
                rol
        )) {

            btnInventario.setEnabled(
                    false
            );

            btnReportes.setEnabled(
                    false
            );

            btnProductos.setEnabled(
                    false
            );
        }

        if ("REPOSICION".equalsIgnoreCase(
                rol
        )) {

            btnVentas.setEnabled(
                    false
            );

            btnReportes.setEnabled(
                    false
            );
        }

        // =========================
        // AGREGAR BOTONES
        // =========================
        grid.add(
                btnVentas
        );

        grid.add(
                btnProductos
        );

        grid.add(
                btnClientes
        );

        grid.add(
                btnInventario
        );

        grid.add(
                btnReclamos
        );

        grid.add(
                btnReportes
        );

        centerPanel.add(
                grid
        );

        root.add(
                centerPanel,
                BorderLayout.CENTER
        );

        // =========================
        // PANEL INFERIOR
        // =========================
        JPanel south =
                new JPanel(
                        new BorderLayout()
                );

        south.setOpaque(
                false
        );

        JLabel lblEstado =
                new JLabel(
                        "● Sistema operativo"
                );

        lblEstado.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        12
                )
        );

        lblEstado.setForeground(
                new Color(
                        40,
                        150,
                        70
                )
        );

        JButton btnSalir =
                new JButton(
                        "Cerrar sesión"
                );

        btnSalir.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        13
                )
        );

        btnSalir.setBackground(
                new Color(
                        60,
                        60,
                        60
                )
        );

        btnSalir.setForeground(
                Color.WHITE
        );

        btnSalir.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );

        btnSalir.setFocusPainted(
                false
        );

        btnSalir.addActionListener(
                e -> {

                    new LoginView()
                            .setVisible(true);

                    dispose();
                }
        );

        south.add(
                lblEstado,
                BorderLayout.WEST
        );

        south.add(
                btnSalir,
                BorderLayout.EAST
        );

        root.add(
                south,
                BorderLayout.SOUTH
        );

        setContentPane(
                root
        );

        // =========================
        // CARGAR DATOS INICIALES
        // =========================
        actualizarDashboard();
    }

    // =========================
    // CREAR TARJETA
    // =========================
    private JPanel crearTarjeta(
            String titulo,
            JLabel valor,
            Color color
    ) {

        JPanel panel =
                new JPanel();

        panel.setLayout(
                new BoxLayout(
                        panel,
                        BoxLayout.Y_AXIS
                )
        );

        panel.setBackground(
                color
        );

        panel.setBorder(
                new EmptyBorder(
                        15,
                        15,
                        15,
                        15
                )
        );

        JLabel lblTitulo =
                new JLabel(
                        titulo
                );

        lblTitulo.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        13
                )
        );

        lblTitulo.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        valor.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        23
                )
        );

        valor.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        panel.add(
                lblTitulo
        );

        panel.add(
                Box.createVerticalStrut(
                        10
                )
        );

        panel.add(
                valor
        );

        return panel;
    }

    // =========================
    // CREAR BOTÓN DEL MENÚ
    // =========================
    private JButton crearBoton(
            String titulo,
            String descripcion,
            Color color
    ) {

        JButton boton =
                new JButton(
                        "<html>"
                        + "<div style='text-align:center;'>"
                        + "<span style='font-size:17px;'>"
                        + "<b>"
                        + titulo
                        + "</b>"
                        + "</span>"
                        + "<br><br>"
                        + "<span style='font-size:11px;'>"
                        + descripcion
                        + "</span>"
                        + "</div>"
                        + "</html>"
                );

        boton.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        14
                )
        );

        boton.setBackground(
                color
        );

        boton.setForeground(
                new Color(
                        35,
                        35,
                        35
                )
        );

        boton.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );

        boton.setFocusPainted(
                false
        );

        boton.putClientProperty(
                "JButton.buttonType",
                "roundRect"
        );

        return boton;
    }

    // =========================
    // ACTUALIZAR DASHBOARD
    // =========================
    private void actualizarDashboard() {

        try {

            // =========================
            // STOCK BAJO
            // =========================
            List<Producto> productos =
                    productoDAO.listar("");

            long stockBajo =
                    productos.stream()
                            .filter(
                                    p ->
                                            p.isActivo()
                                            && p.getStock() <= 5
                            )
                            .count();

            lblStockBajo.setText(
                    String.valueOf(
                            stockBajo
                    )
            );

            // =========================
            // VENTAS
            // =========================
            List<ReporteDAO.VentaReporteRow> ventas =
                    reporteDAO.ventasPorRango(
                            "0000-01-01 00:00:00",
                            "9999-12-31 23:59:59"
                    );

            lblVentas.setText(
                    String.valueOf(
                            ventas.size()
                    )
            );

            // =========================
            // TOTAL VENDIDO
            // =========================
            double total =
                    ventas.stream()
                            .mapToDouble(
                                    v -> v.total
                            )
                            .sum();

            lblTotal.setText(
                    "S/ "
                    + String.format(
                            "%.2f",
                            total
                    )
            );

            // =========================
            // RECLAMOS PENDIENTES
            // =========================
            List<ReclamoDAO.ReclamoRow> reclamos =
                    reclamoDAO.listar("");

            long pendientes =
                    reclamos.stream()
                            .filter(
                                    r ->
                                            !"RESUELTO"
                                                    .equalsIgnoreCase(
                                                            r.estado
                                                    )
                            )
                            .count();

            lblReclamos.setText(
                    String.valueOf(
                            pendientes
                    )
            );

            // =========================
            // ALERTA VISUAL INVENTARIO
            // =========================
            if (stockBajo > 0) {

                btnInventario.setBackground(
                        new Color(
                                255,
                                180,
                                180
                        )
                );

                btnInventario.setToolTipText(
                        "Atención: "
                        + stockBajo
                        + " producto(s) tienen stock bajo."
                );

            } else {

                btnInventario.setBackground(
                        new Color(
                                190,
                                235,
                                200
                        )
                );

                btnInventario.setToolTipText(
                        "El inventario no presenta alertas de stock bajo."
                );
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "No se pudo actualizar el Dashboard: "
                    + e.getMessage()
            );
        }
    }
}