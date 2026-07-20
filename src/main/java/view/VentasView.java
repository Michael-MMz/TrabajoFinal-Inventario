package view;

import dao.ClienteDAO;
import dao.ProductoDAO;
import dao.VentaDAO;
import model.Cliente;
import model.Producto;
import model.VentaItem;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class VentasView extends JFrame {

    private final int idUsuario;

    private final ProductoDAO productoDAO =
            new ProductoDAO();

    private final ClienteDAO clienteDAO =
            new ClienteDAO();

    private final VentaDAO ventaDAO =
            new VentaDAO();

    // =========================
    // CLIENTE
    // =========================
    private final JTextField txtDniCliente =
            new JTextField(10);

    private final JLabel lblCliente =
            new JLabel("Cliente: Público general");

    private Cliente clienteSeleccionado =
            null;

    // =========================
    // AGREGAR PRODUCTO
    // =========================
    private final JTextField txtCodigoProd =
            new JTextField(12);

    private final JTextField txtCantidad =
            new JTextField(5);

    // =========================
    // BUSCADOR DE PRODUCTOS
    // =========================
    private final JTextField txtBuscarProducto =
            new JTextField(15);

    // =========================
    // TABLA PRODUCTOS
    // =========================
    private final DefaultTableModel modelProductos =
            new DefaultTableModel(
                    new Object[]{
                        "Código",
                        "Producto",
                        "Precio",
                        "Stock"
                    }, 0) {

                @Override
                public boolean isCellEditable(
                        int r,
                        int c
                ) {
                    return false;
                }
            };

    private final JTable tableProductos =
            new JTable(modelProductos);

    // =========================
    // TABLA CARRITO
    // =========================
    private final DefaultTableModel model =
            new DefaultTableModel(
                    new Object[]{
                        "Código",
                        "Producto",
                        "Precio",
                        "Cantidad",
                        "Subtotal"
                    }, 0) {

                @Override
                public boolean isCellEditable(
                        int r,
                        int c
                ) {
                    return false;
                }
            };

    private final JTable table =
            new JTable(model);

    // =========================
    // TOTAL
    // =========================
    private final JLabel lblTotal =
            new JLabel("Total: S/ 0.00");

    // =========================
    // CARRITO
    // =========================
    private final List<VentaItem> carrito =
            new ArrayList<>();

    public VentasView(
            int idUsuario
    ) {

        this.idUsuario =
                idUsuario;

        setTitle(
                "Tiendas Mass - Ventas"
        );

        setSize(
                1200,
                700
        );

        setLocationRelativeTo(
                null
        );

        setDefaultCloseOperation(
                DISPOSE_ON_CLOSE
        );

        // =========================
        // PANEL PRINCIPAL
        // =========================
        JPanel root =
                new JPanel(
                        new BorderLayout(
                                15,
                                15
                        )
                );

        root.setBackground(
                new Color(
                        248,
                        249,
                        250
                )
        );

        root.setBorder(
                new EmptyBorder(
                        0,
                        25,
                        20,
                        25
                )
        );

        // =========================
        // ENCABEZADO
        // =========================
        JPanel header =
                new JPanel(
                        new BorderLayout()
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
                        18,
                        25,
                        18,
                        25
                )
        );

        JPanel headerText =
                new JPanel();

        headerText.setLayout(
                new BoxLayout(
                        headerText,
                        BoxLayout.Y_AXIS
                )
        );

        headerText.setOpaque(
                false
        );

        JLabel lblTitulo =
                new JLabel(
                        "Registro de Ventas"
                );

        lblTitulo.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        25
                )
        );

        JLabel lblSubtitulo =
                new JLabel(
                        "Selecciona productos y registra una nueva venta"
                );

        lblSubtitulo.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        13
                )
        );

        lblSubtitulo.setForeground(
                new Color(
                        70,
                        70,
                        70
                )
        );

        headerText.add(
                lblTitulo
        );

        headerText.add(
                Box.createVerticalStrut(
                        3
                )
        );

        headerText.add(
                lblSubtitulo
        );

        header.add(
                headerText,
                BorderLayout.WEST
        );

        root.add(
                header,
                BorderLayout.NORTH
        );

        // =========================
        // CONTENIDO PRINCIPAL
        // =========================
        JPanel contenido =
                new JPanel(
                        new BorderLayout(
                                12,
                                12
                        )
                );

        contenido.setOpaque(
                false
        );

        // =========================
        // PANEL SUPERIOR
        // =========================
        JPanel superior =
                new JPanel(
                        new GridLayout(
                                2,
                                1,
                                5,
                                5
                        )
                );

        superior.setOpaque(
                false
        );

        // =========================
        // CLIENTE
        // =========================
        JPanel panelCliente =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.LEFT,
                                10,
                                8
                        )
                );

        panelCliente.setBackground(
                Color.WHITE
        );

        panelCliente.setBorder(
                BorderFactory.createTitledBorder(
                        "Cliente (opcional)"
                )
        );

        panelCliente.add(
                new JLabel(
                        "DNI:"
                )
        );

        panelCliente.add(
                txtDniCliente
        );

        JButton btnBuscarCli =
                new JButton(
                        "Buscar cliente"
                );

        btnBuscarCli.addActionListener(
                e -> buscarCliente()
        );

        JButton btnQuitarCli =
                new JButton(
                        "Quitar"
                );

        btnQuitarCli.addActionListener(
                e -> quitarCliente()
        );

        lblCliente.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        13
                )
        );

        lblCliente.setForeground(
                new Color(
                        60,
                        120,
                        70
                )
        );

        panelCliente.add(
                btnBuscarCli
        );

        panelCliente.add(
                btnQuitarCli
        );

        panelCliente.add(
                lblCliente
        );

        // =========================
        // AGREGAR PRODUCTO
        // =========================
        JPanel panelAgregar =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.LEFT,
                                10,
                                8
                        )
                );

        panelAgregar.setBackground(
                Color.WHITE
        );

        panelAgregar.setBorder(
                BorderFactory.createTitledBorder(
                        "Agregar producto al carrito"
                )
        );

        panelAgregar.add(
                new JLabel(
                        "Código:"
                )
        );

        panelAgregar.add(
                txtCodigoProd
        );

        panelAgregar.add(
                new JLabel(
                        "Cantidad:"
                )
        );

        txtCantidad.setText(
                "1"
        );

        panelAgregar.add(
                txtCantidad
        );

        JButton btnAdd =
                new JButton(
                        "Agregar"
                );

        btnAdd.setBackground(
                new Color(
                        255,
                        214,
                        0
                )
        );

        btnAdd.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        13
                )
        );

        btnAdd.setFocusPainted(
                false
        );

        btnAdd.addActionListener(
                e -> agregarProducto()
        );

        JButton btnQuitar =
                new JButton(
                        "Quitar ítem"
                );

        btnQuitar.addActionListener(
                e -> quitarItem()
        );

        panelAgregar.add(
                btnAdd
        );

        panelAgregar.add(
                btnQuitar
        );

        superior.add(
                panelCliente
        );

        superior.add(
                panelAgregar
        );

        contenido.add(
                superior,
                BorderLayout.NORTH
        );

        // =========================
        // PANEL DE TABLAS
        // =========================
        JPanel panelTablas =
                new JPanel(
                        new GridLayout(
                                1,
                                2,
                                12,
                                0
                        )
                );

        panelTablas.setOpaque(
                false
        );

        // =========================
        // PRODUCTOS DISPONIBLES
        // =========================
        JPanel panelProductos =
                new JPanel(
                        new BorderLayout(
                                5,
                                5
                        )
                );

        panelProductos.setBackground(
                Color.WHITE
        );

        panelProductos.setBorder(
                BorderFactory.createTitledBorder(
                        "Productos disponibles"
                )
        );

        JPanel buscarProducto =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.LEFT
                        )
                );

        buscarProducto.setOpaque(
                false
        );

        buscarProducto.add(
                new JLabel(
                        "Buscar:"
                )
        );

        buscarProducto.add(
                txtBuscarProducto
        );

        JButton btnBuscarProducto =
                new JButton(
                        "Buscar"
                );

        btnBuscarProducto.addActionListener(
                e -> cargarProductos()
        );

        JButton btnActualizarProductos =
                new JButton(
                        "Actualizar"
                );

        btnActualizarProductos.addActionListener(
                e -> {
                    txtBuscarProducto.setText("");
                    cargarProductos();
                }
        );

        buscarProducto.add(
                btnBuscarProducto
        );

        buscarProducto.add(
                btnActualizarProductos
        );

        panelProductos.add(
                buscarProducto,
                BorderLayout.NORTH
        );

        tableProductos.setRowHeight(
                28
        );

        tableProductos.setSelectionMode(
                ListSelectionModel
                        .SINGLE_SELECTION
        );

        tableProductos.getTableHeader()
                .setFont(
                        new Font(
                                "Segoe UI",
                                Font.BOLD,
                                12
                        )
                );

        tableProductos.setShowVerticalLines(
                false
        );

        // =========================
        // DOBLE CLIC EN PRODUCTO
        // =========================
        tableProductos.addMouseListener(
                new java.awt.event.MouseAdapter() {

                    @Override
                    public void mouseClicked(
                            java.awt.event.MouseEvent e
                    ) {

                        if (e.getClickCount()
                                == 2) {

                            seleccionarProducto();
                        }
                    }
                }
        );

        panelProductos.add(
                new JScrollPane(
                        tableProductos
                ),
                BorderLayout.CENTER
        );

        JLabel ayuda =
                new JLabel(
                        "Doble clic para seleccionar un producto"
                );

        ayuda.setFont(
                new Font(
                        "Segoe UI",
                        Font.ITALIC,
                        11
                )
        );

        ayuda.setForeground(
                Color.GRAY
        );

        ayuda.setBorder(
                new EmptyBorder(
                        5,
                        5,
                        5,
                        5
                )
        );

        panelProductos.add(
                ayuda,
                BorderLayout.SOUTH
        );

        // =========================
        // CARRITO
        // =========================
        JPanel panelCarrito =
                new JPanel(
                        new BorderLayout()
                );

        panelCarrito.setBackground(
                Color.WHITE
        );

        panelCarrito.setBorder(
                BorderFactory.createTitledBorder(
                        "Carrito de venta"
                )
        );

        table.setRowHeight(
                28
        );

        table.setSelectionMode(
                ListSelectionModel
                        .SINGLE_SELECTION
        );

        table.getTableHeader()
                .setFont(
                        new Font(
                                "Segoe UI",
                                Font.BOLD,
                                12
                        )
                );

        table.setShowVerticalLines(
                false
        );

        panelCarrito.add(
                new JScrollPane(
                        table
                ),
                BorderLayout.CENTER
        );

        panelTablas.add(
                panelProductos
        );

        panelTablas.add(
                panelCarrito
        );

        contenido.add(
                panelTablas,
                BorderLayout.CENTER
        );

        root.add(
                contenido,
                BorderLayout.CENTER
        );

        // =========================
        // PANEL INFERIOR
        // =========================
        JPanel south =
                new JPanel(
                        new BorderLayout(
                                20,
                                10
                        )
                );

        south.setBackground(
                Color.WHITE
        );

        south.setBorder(
                new EmptyBorder(
                        15,
                        20,
                        15,
                        20
                )
        );

        lblTotal.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        22
                )
        );

        lblTotal.setForeground(
                new Color(
                        40,
                        140,
                        70
                )
        );

        JButton btnFinalizar =
                new JButton(
                        "Finalizar venta"
                );

        btnFinalizar.setBackground(
                new Color(
                        55,
                        170,
                        90
                )
        );

        btnFinalizar.setForeground(
                Color.WHITE
        );

        btnFinalizar.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        14
                )
        );

        btnFinalizar.setFocusPainted(
                false
        );

        btnFinalizar.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );

        btnFinalizar.putClientProperty(
                "JButton.buttonType",
                "roundRect"
        );

        btnFinalizar.addActionListener(
                e -> finalizar()
        );

        south.add(
                lblTotal,
                BorderLayout.WEST
        );

        south.add(
                btnFinalizar,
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
        // CARGAR PRODUCTOS
        // =========================
        cargarProductos();
    }

    // =========================
    // BUSCAR CLIENTE
    // =========================
    private void buscarCliente() {

        String dni =
                txtDniCliente
                        .getText()
                        .trim();

        if (dni.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Ingrese DNI."
            );

            return;
        }

        Cliente c =
                clienteDAO.buscarPorDni(
                        dni
                );

        if (c == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Cliente no encontrado. Puede registrarlo en el módulo Clientes."
            );

            clienteSeleccionado =
                    null;

            lblCliente.setText(
                    "Cliente: Público general"
            );

            return;
        }

        clienteSeleccionado =
                c;

        lblCliente.setText(
                "Cliente: "
                + c.getNombres()
                + " "
                + c.getApellidos()
        );
    }

    // =========================
    // QUITAR CLIENTE
    // =========================
    private void quitarCliente() {

        clienteSeleccionado =
                null;

        txtDniCliente.setText(
                ""
        );

        lblCliente.setText(
                "Cliente: Público general"
        );
    }

    // =========================
    // CARGAR PRODUCTOS
    // =========================
    private void cargarProductos() {

        List<Producto> productos =
                productoDAO.listar(
                        txtBuscarProducto
                                .getText()
                );

        modelProductos.setRowCount(
                0
        );

        for (Producto p :
                productos) {

            if (p.isActivo()) {

                modelProductos.addRow(
                        new Object[]{
                            p.getCodigo(),
                            p.getNombre(),
                            String.format(
                                    "S/ %.2f",
                                    p.getPrecio()
                            ),
                            p.getStock()
                        }
                );
            }
        }
    }

    // =========================
    // SELECCIONAR PRODUCTO
    // =========================
    private void seleccionarProducto() {

        int row =
                tableProductos
                        .getSelectedRow();

        if (row < 0) {
            return;
        }

        String codigo =
                modelProductos
                        .getValueAt(
                                row,
                                0
                        )
                        .toString();

        txtCodigoProd.setText(
                codigo
        );

        txtCantidad.requestFocus();

        txtCantidad.selectAll();
    }

    // =========================
    // AGREGAR PRODUCTO
    // =========================
    private void agregarProducto() {

        try {

            String cod =
                    txtCodigoProd
                            .getText()
                            .trim();

            int cant =
                    Integer.parseInt(
                            txtCantidad
                                    .getText()
                                    .trim()
                    );

            if (cod.isEmpty()
                    || cant <= 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "Ingrese un código válido y una cantidad mayor a 0."
                );

                return;
            }

            Producto p =
                    productoDAO
                            .buscarPorCodigo(
                                    cod
                            );

            if (p == null) {

                JOptionPane.showMessageDialog(
                        this,
                        "Producto no existe."
                );

                return;
            }

            if (!p.isActivo()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Producto inactivo."
                );

                return;
            }

            if (p.getStock()
                    < cant) {

                JOptionPane.showMessageDialog(
                        this,
                        "Stock insuficiente. Stock disponible: "
                        + p.getStock()
                );

                return;
            }

            // =========================
            // PRODUCTO YA EN CARRITO
            // =========================
            for (VentaItem it :
                    new ArrayList<>(
                            carrito
                    )) {

                if (it.getCodigo()
                        .equalsIgnoreCase(
                                cod
                        )) {

                    int nueva =
                            it.getCantidad()
                            + cant;

                    if (p.getStock()
                            < nueva) {

                        JOptionPane.showMessageDialog(
                                this,
                                "Stock insuficiente para agregar esa cantidad. Stock disponible: "
                                + p.getStock()
                        );

                        return;
                    }

                    carrito.remove(
                            it
                    );

                    carrito.add(
                            new VentaItem(
                                    p.getCodigo(),
                                    p.getNombre(),
                                    p.getPrecio(),
                                    nueva
                            )
                    );

                    refrescarTabla();

                    limpiarProductoSeleccionado();

                    return;
                }
            }

            // =========================
            // NUEVO PRODUCTO
            // =========================
            carrito.add(
                    new VentaItem(
                            p.getCodigo(),
                            p.getNombre(),
                            p.getPrecio(),
                            cant
                    )
            );

            refrescarTabla();

            limpiarProductoSeleccionado();

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "La cantidad debe ser un número entero."
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error: "
                    + e.getMessage()
            );
        }
    }

    // =========================
    // LIMPIAR SELECCIÓN
    // =========================
    private void limpiarProductoSeleccionado() {

        txtCodigoProd.setText(
                ""
        );

        txtCantidad.setText(
                "1"
        );

        txtCodigoProd.requestFocus();
    }

    // =========================
    // QUITAR ÍTEM
    // =========================
    private void quitarItem() {

        int row =
                table.getSelectedRow();

        if (row < 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Seleccione un ítem del carrito."
            );

            return;
        }

        String codigo =
                model.getValueAt(
                        row,
                        0
                ).toString();

        carrito.removeIf(
                it ->
                        it.getCodigo()
                                .equalsIgnoreCase(
                                        codigo
                                )
        );

        refrescarTabla();
    }

    // =========================
    // REFRESCAR CARRITO
    // =========================
    private void refrescarTabla() {

        model.setRowCount(
                0
        );

        double total =
                0;

        for (VentaItem it :
                carrito) {

            double subtotal =
                    it.getSubtotal();

            total +=
                    subtotal;

            model.addRow(
                    new Object[]{
                        it.getCodigo(),
                        it.getNombre(),
                        String.format(
                                "S/ %.2f",
                                it.getPrecio()
                        ),
                        it.getCantidad(),
                        String.format(
                                "S/ %.2f",
                                subtotal
                        )
                    }
            );
        }

        lblTotal.setText(
                "Total: S/ "
                + String.format(
                        "%.2f",
                        total
                )
        );
    }

    // =========================
    // FINALIZAR VENTA
    // =========================
    private void finalizar() {

        try {

            if (carrito.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "El carrito está vacío."
                );

                return;
            }

            // =========================
            // CALCULAR TOTAL
            // =========================
            double total =
                    0;

            for (VentaItem item :
                    carrito) {

                total +=
                        item.getSubtotal();
            }

            // =========================
            // CONFIRMACIÓN
            // =========================
            int confirmacion =
                    JOptionPane.showConfirmDialog(
                            this,
                            "Total de la venta: S/ "
                            + String.format(
                                    "%.2f",
                                    total
                            )
                            + "\n\n¿Desea finalizar la venta?",
                            "Confirmar venta",
                            JOptionPane.YES_NO_OPTION,
                            JOptionPane.QUESTION_MESSAGE
                    );

            if (confirmacion
                    != JOptionPane.YES_OPTION) {

                return;
            }

            Integer idCliente =
                    clienteSeleccionado
                            == null
                            ? null
                            : clienteSeleccionado
                                    .getIdCliente();

            int idVenta =
                    ventaDAO.registrarVenta(
                            idUsuario,
                            idCliente,
                            new ArrayList<>(
                                    carrito
                            )
                    );

            JOptionPane.showMessageDialog(
                    this,
                    "Venta registrada correctamente.\n"
                    + "N° de venta: "
                    + idVenta
                    + "\n"
                    + "Total: S/ "
                    + String.format(
                            "%.2f",
                            total
                    )
            );

            // =========================
            // LIMPIAR VENTA
            // =========================
            carrito.clear();

            clienteSeleccionado =
                    null;

            txtDniCliente.setText(
                    ""
            );

            lblCliente.setText(
                    "Cliente: Público general"
            );

            limpiarProductoSeleccionado();

            refrescarTabla();

            // Actualiza el stock mostrado
            cargarProductos();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error al registrar la venta: "
                    + e.getMessage()
            );
        }
    }
}