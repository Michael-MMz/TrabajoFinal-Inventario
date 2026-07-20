package view;

import dao.InventarioDAO;
import dao.ProductoDAO;
import model.Producto;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class InventarioIngresoView extends JFrame {

    private final ProductoDAO productoDAO = new ProductoDAO();
    private final InventarioDAO inventarioDAO = new InventarioDAO();

    private final JTextField txtFiltro = new JTextField(18);
    private final JTextField txtCantidad = new JTextField(8);
    private final JTextField txtMotivo = new JTextField(20);

    private final DefaultTableModel model = new DefaultTableModel(
            new Object[]{
                "Código",
                "Nombre",
                "Precio",
                "Stock",
                "Activo"
            }, 0) {

        @Override
        public boolean isCellEditable(int r, int c) {
            return false;
        }
    };

    private final JTable table = new JTable(model);

    public InventarioIngresoView() {

        setTitle("Tiendas Mass - Gestión de Inventario");
        setSize(1050, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        // =========================
        // PANEL PRINCIPAL
        // =========================
        JPanel root = new JPanel(
                new BorderLayout(15, 15)
        );

        root.setBackground(
                new Color(248, 249, 250)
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
        JPanel header = new JPanel(
                new BorderLayout()
        );

        header.setBackground(
                new Color(255, 214, 0)
        );

        header.setBorder(
                new EmptyBorder(
                        18,
                        25,
                        18,
                        25
                )
        );

        JPanel headerText = new JPanel();

        headerText.setLayout(
                new BoxLayout(
                        headerText,
                        BoxLayout.Y_AXIS
                )
        );

        headerText.setOpaque(false);

        JLabel lblTitulo = new JLabel(
                "Gestión de Inventario"
        );

        lblTitulo.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        25
                )
        );

        JLabel lblSubtitulo = new JLabel(
                "Registra el ingreso de productos y actualiza el stock"
        );

        lblSubtitulo.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        13
                )
        );

        lblSubtitulo.setForeground(
                new Color(70, 70, 70)
        );

        headerText.add(lblTitulo);
        headerText.add(
                Box.createVerticalStrut(3)
        );
        headerText.add(lblSubtitulo);

        header.add(
                headerText,
                BorderLayout.WEST
        );

        root.add(
                header,
                BorderLayout.NORTH
        );

        // =========================
        // CONTENIDO
        // =========================
        JPanel contenido = new JPanel(
                new BorderLayout(10, 10)
        );

        contenido.setOpaque(false);

        // =========================
        // BUSCADOR
        // =========================
        JPanel top = new JPanel(
                new FlowLayout(
                        FlowLayout.LEFT,
                        10,
                        10
                )
        );

        top.setBackground(Color.WHITE);

        JLabel lblBuscar = new JLabel(
                "Buscar producto:"
        );

        lblBuscar.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        13
                )
        );

        txtFiltro.putClientProperty(
                "JTextField.placeholderText",
                "Código o nombre"
        );

        JButton btnBuscar = new JButton(
                "Buscar"
        );

        btnBuscar.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );

        btnBuscar.addActionListener(
                e -> cargar()
        );

        JButton btnActualizar = new JButton(
                "Actualizar lista"
        );

        btnActualizar.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );

        btnActualizar.addActionListener(
                e -> {
                    txtFiltro.setText("");
                    cargar();
                }
        );

        top.add(lblBuscar);
        top.add(txtFiltro);
        top.add(btnBuscar);
        top.add(btnActualizar);

        contenido.add(
                top,
                BorderLayout.NORTH
        );

        // =========================
        // TABLA
        // =========================
        table.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        table.setRowHeight(30);

        table.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        13
                )
        );

        table.getTableHeader().setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        13
                )
        );

        table.setShowVerticalLines(false);

        table.setFillsViewportHeight(true);

        JScrollPane sp = new JScrollPane(
                table
        );

        JPanel panelTabla = new JPanel(
                new BorderLayout()
        );

        panelTabla.setBackground(
                Color.WHITE
        );

        panelTabla.setBorder(
                BorderFactory.createTitledBorder(
                        "Productos disponibles"
                )
        );

        panelTabla.add(
                sp,
                BorderLayout.CENTER
        );

        JLabel lblAyuda = new JLabel(
                "Seleccione un producto para registrar un nuevo ingreso de stock"
        );

        lblAyuda.setFont(
                new Font(
                        "Segoe UI",
                        Font.ITALIC,
                        11
                )
        );

        lblAyuda.setForeground(
                Color.GRAY
        );

        lblAyuda.setBorder(
                new EmptyBorder(
                        5,
                        5,
                        5,
                        5
                )
        );

        panelTabla.add(
                lblAyuda,
                BorderLayout.SOUTH
        );

        contenido.add(
                panelTabla,
                BorderLayout.CENTER
        );

        root.add(
                contenido,
                BorderLayout.CENTER
        );

        // =========================
        // PANEL REGISTRAR INGRESO
        // =========================
        JPanel south = new JPanel(
                new FlowLayout(
                        FlowLayout.LEFT,
                        12,
                        15
                )
        );

        south.setBackground(
                Color.WHITE
        );

        south.setBorder(
                BorderFactory.createTitledBorder(
                        "Registrar ingreso de inventario"
                )
        );

        JLabel lblCantidad = new JLabel(
                "Cantidad:"
        );

        lblCantidad.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        13
                )
        );

        txtCantidad.putClientProperty(
                "JTextField.placeholderText",
                "Ej. 20"
        );

        JLabel lblMotivo = new JLabel(
                "Motivo:"
        );

        lblMotivo.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        13
                )
        );

        txtMotivo.putClientProperty(
                "JTextField.placeholderText",
                "Ej. Reposición de mercadería"
        );

        JButton btnIngreso = new JButton(
                "Registrar ingreso"
        );

        btnIngreso.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        13
                )
        );

        btnIngreso.setBackground(
                new Color(55, 170, 90)
        );

        btnIngreso.setForeground(
                Color.WHITE
        );

        btnIngreso.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );

        btnIngreso.setFocusPainted(false);

        btnIngreso.putClientProperty(
                "JButton.buttonType",
                "roundRect"
        );

        btnIngreso.addActionListener(
                e -> registrarIngreso()
        );

        south.add(lblCantidad);
        south.add(txtCantidad);
        south.add(lblMotivo);
        south.add(txtMotivo);
        south.add(btnIngreso);

        root.add(
                south,
                BorderLayout.SOUTH
        );

        setContentPane(root);

        cargar();
    }

    // =========================
    // CARGAR PRODUCTOS
    // =========================
    private void cargar() {

        List<Producto> list =
                productoDAO.listar(
                        txtFiltro.getText()
                );

        model.setRowCount(0);

        for (Producto p : list) {

            model.addRow(
                    new Object[]{
                        p.getCodigo(),
                        p.getNombre(),
                        String.format(
                                "%.2f",
                                p.getPrecio()
                        ),
                        p.getStock(),
                        p.isActivo()
                                ? "SI"
                                : "NO"
                    }
            );
        }
    }

    // =========================
    // REGISTRAR INGRESO
    // =========================
    private void registrarIngreso() {

        try {

            int row =
                    table.getSelectedRow();

            if (row < 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "Seleccione un producto."
                );

                return;
            }

            String codigo =
                    model.getValueAt(
                            row,
                            0
                    ).toString();

            String cantidadTexto =
                    txtCantidad
                            .getText()
                            .trim();

            if (cantidadTexto.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Ingrese una cantidad."
                );

                return;
            }

            int cant =
                    Integer.parseInt(
                            cantidadTexto
                    );

            if (cant <= 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "La cantidad debe ser mayor que cero."
                );

                return;
            }

            String motivo =
                    txtMotivo
                            .getText()
                            .trim();

            if (motivo.isEmpty()) {

                motivo = "INGRESO";
            }

            inventarioDAO.registrarIngreso(
                    codigo,
                    cant,
                    motivo
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Ingreso registrado correctamente."
            );

            txtCantidad.setText("");
            txtMotivo.setText("");

            cargar();

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "La cantidad debe ser un número válido."
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error: "
                    + e.getMessage()
            );
        }
    }
}