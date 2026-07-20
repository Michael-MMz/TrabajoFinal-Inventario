package view;

import dao.ProductoDAO;
import model.Producto;
import org.apache.commons.lang3.StringUtils;
import util.LoggerUtil;
import util.ExcelUtil;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.File;
import java.util.List;

public class ProductosView extends JFrame {

    private final ProductoDAO dao = new ProductoDAO();

    private final JTextField txtFiltro = new JTextField(18);

    private final JTextField txtId = new JTextField();
    private final JTextField txtCodigo = new JTextField();
    private final JTextField txtNombre = new JTextField();
    private final JTextField txtPrecio = new JTextField();
    private final JTextField txtStock = new JTextField();

    private final JCheckBox chkActivo =
            new JCheckBox("Producto activo", true);

    private final DefaultTableModel model =
            new DefaultTableModel(
                    new Object[]{
                        "ID",
                        "Código",
                        "Nombre",
                        "Precio",
                        "Stock",
                        "Activo"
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

    public ProductosView() {

        setTitle(
                "Tiendas Mass - Gestión de Productos"
        );

        setSize(
                1050,
                650
        );

        setLocationRelativeTo(
                null
        );

        setDefaultCloseOperation(
                DISPOSE_ON_CLOSE
        );

        txtId.setEditable(
                false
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
                        "Gestión de Productos"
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
                        "Administra el catálogo y stock de productos"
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
        // CONTENIDO
        // =========================
        JPanel contenido =
                new JPanel(
                        new BorderLayout(
                                10,
                                10
                        )
                );

        contenido.setOpaque(
                false
        );

        // =========================
        // BARRA DE BÚSQUEDA
        // =========================
        JPanel top =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.LEFT,
                                10,
                                10
                        )
                );

        top.setBackground(
                Color.WHITE
        );

        JLabel lblBuscar =
                new JLabel(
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

        JButton btnBuscar =
                new JButton(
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

        JButton btnNuevo =
                new JButton(
                        "Nuevo producto"
                );

        btnNuevo.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );

        btnNuevo.addActionListener(
                e -> limpiar()
        );

        JButton btnGuardar =
                new JButton(
                        "Guardar"
                );

        btnGuardar.setBackground(
                new Color(
                        255,
                        214,
                        0
                )
        );

        btnGuardar.setForeground(
                new Color(
                        30,
                        30,
                        30
                )
        );

        btnGuardar.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        13
                )
        );

        btnGuardar.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );

        btnGuardar.putClientProperty(
                "JButton.buttonType",
                "roundRect"
        );

        btnGuardar.addActionListener(
                e -> guardar()
        );

        JButton btnExcel =
                new JButton(
                        "Exportar Excel"
                );

        btnExcel.setBackground(
                new Color(
                        55,
                        160,
                        90
                )
        );

        btnExcel.setForeground(
                Color.WHITE
        );

        btnExcel.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        13
                )
        );

        btnExcel.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );

        btnExcel.putClientProperty(
                "JButton.buttonType",
                "roundRect"
        );

        btnExcel.addActionListener(
                e -> exportarExcel()
        );

        top.add(
                lblBuscar
        );

        top.add(
                txtFiltro
        );

        top.add(
                btnBuscar
        );

        top.add(
                btnNuevo
        );

        top.add(
                btnGuardar
        );

        top.add(
                btnExcel
        );

        contenido.add(
                top,
                BorderLayout.NORTH
        );

        // =========================
        // FORMULARIO
        // =========================
        JPanel form =
                new JPanel(
                        new GridBagLayout()
                );

        form.setBackground(
                Color.WHITE
        );

        form.setBorder(
                BorderFactory
                        .createTitledBorder(
                                "Datos del producto"
                        )
        );

        GridBagConstraints c =
                new GridBagConstraints();

        c.insets =
                new Insets(
                        8,
                        10,
                        8,
                        10
                );

        c.anchor =
                GridBagConstraints.WEST;

        c.fill =
                GridBagConstraints.HORIZONTAL;

        // ID
        agregarCampo(
                form,
                c,
                0,
                "ID:",
                txtId
        );

        // Código
        agregarCampo(
                form,
                c,
                1,
                "Código:",
                txtCodigo
        );

        // Nombre
        agregarCampo(
                form,
                c,
                2,
                "Nombre:",
                txtNombre
        );

        // Precio
        agregarCampo(
                form,
                c,
                3,
                "Precio (S/):",
                txtPrecio
        );

        // Stock
        agregarCampo(
                form,
                c,
                4,
                "Stock:",
                txtStock
        );

        c.gridx =
                1;

        c.gridy =
                5;

        form.add(
                chkActivo,
                c
        );

        // =========================
        // TABLA
        // =========================
        table.setSelectionMode(
                ListSelectionModel
                        .SINGLE_SELECTION
        );

        table.setRowHeight(
                30
        );

        table.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        13
                )
        );

        table.getTableHeader()
                .setFont(
                        new Font(
                                "Segoe UI",
                                Font.BOLD,
                                13
                        )
                );

        table.setShowVerticalLines(
                false
        );

        table.setFillsViewportHeight(
                true
        );

        table.getSelectionModel()
                .addListSelectionListener(
                        e -> {

                            if (!e
                                    .getValueIsAdjusting()) {

                                seleccionar();
                            }
                        }
                );

        JScrollPane sp =
                new JScrollPane(
                        table
                );

        JPanel panelTabla =
                new JPanel(
                        new BorderLayout()
                );

        panelTabla.setBackground(
                Color.WHITE
        );

        panelTabla.setBorder(
                BorderFactory
                        .createTitledBorder(
                                "Listado de productos"
                        )
        );

        panelTabla.add(
                sp,
                BorderLayout.CENTER
        );

        // =========================
        // DIVISIÓN
        // =========================
        JSplitPane split =
                new JSplitPane(
                        JSplitPane.HORIZONTAL_SPLIT,
                        form,
                        panelTabla
                );

        split.setResizeWeight(
                0.30
        );

        split.setDividerLocation(
                300
        );

        split.setBorder(
                null
        );

        contenido.add(
                split,
                BorderLayout.CENTER
        );

        root.add(
                contenido,
                BorderLayout.CENTER
        );

        setContentPane(
                root
        );

        cargar();
    }

    // =========================
    // AGREGAR CAMPO AL FORMULARIO
    // =========================
    private void agregarCampo(
            JPanel panel,
            GridBagConstraints c,
            int fila,
            String texto,
            JTextField campo
    ) {

        JLabel label =
                new JLabel(
                        texto
                );

        label.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        13
                )
        );

        c.gridx =
                0;

        c.gridy =
                fila;

        c.weightx =
                0;

        panel.add(
                label,
                c
        );

        c.gridx =
                1;

        c.weightx =
                1;

        campo.setPreferredSize(
                new Dimension(
                        170,
                        35
                )
        );

        panel.add(
                campo,
                c
        );
    }

    // =========================
    // CARGAR PRODUCTOS
    // =========================
    private void cargar() {

        List<Producto> list =
                dao.listar(
                        txtFiltro
                                .getText()
                );

        model.setRowCount(
                0
        );

        for (Producto p :
                list) {

            model.addRow(
                    new Object[]{
                        p.getIdProducto(),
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
    // SELECCIONAR PRODUCTO
    // =========================
    private void seleccionar() {

        int row =
                table
                        .getSelectedRow();

        if (row < 0) {
            return;
        }

        txtId.setText(
                model
                        .getValueAt(
                                row,
                                0
                        )
                        .toString()
        );

        txtCodigo.setText(
                model
                        .getValueAt(
                                row,
                                1
                        )
                        .toString()
        );

        txtNombre.setText(
                model
                        .getValueAt(
                                row,
                                2
                        )
                        .toString()
        );

        txtPrecio.setText(
                model
                        .getValueAt(
                                row,
                                3
                        )
                        .toString()
        );

        txtStock.setText(
                model
                        .getValueAt(
                                row,
                                4
                        )
                        .toString()
        );

        chkActivo.setSelected(
                "SI".equals(
                        model
                                .getValueAt(
                                        row,
                                        5
                                )
                                .toString()
                )
        );
    }

    // =========================
    // LIMPIAR FORMULARIO
    // =========================
    private void limpiar() {

        txtId.setText(
                ""
        );

        txtCodigo.setText(
                ""
        );

        txtNombre.setText(
                ""
        );

        txtPrecio.setText(
                ""
        );

        txtStock.setText(
                "0"
        );

        chkActivo.setSelected(
                true
        );

        table.clearSelection();

        txtCodigo.requestFocus();
    }

    // =========================
    // GUARDAR PRODUCTO
    // =========================
    private void guardar() {

        try {

            String codigo =
                    txtCodigo
                            .getText()
                            .trim();

            String nombre =
                    txtNombre
                            .getText()
                            .trim();

            if (StringUtils
                    .isBlank(
                            codigo
                    )
                    || StringUtils
                            .isBlank(
                                    nombre
                            )) {

                JOptionPane
                        .showMessageDialog(
                                this,
                                "Código y nombre son obligatorios."
                        );

                return;
            }

            double precio =
                    Double
                            .parseDouble(
                                    txtPrecio
                                            .getText()
                                            .trim()
                            );

            int stock =
                    Integer
                            .parseInt(
                                    txtStock
                                            .getText()
                                            .trim()
                            );

            Producto p =
                    new Producto();

            p.setCodigo(
                    codigo
            );

            p.setNombre(
                    nombre
            );

            p.setPrecio(
                    precio
            );

            p.setStock(
                    stock
            );

            p.setActivo(
                    chkActivo
                            .isSelected()
            );

            if (StringUtils
                    .isBlank(
                            txtId
                                    .getText()
                    )) {

                dao.insertar(
                        p
                );

                LoggerUtil
                        .LOGGER
                        .info(
                                "Producto registrado: "
                                + p.getNombre()
                        );

                JOptionPane
                        .showMessageDialog(
                                this,
                                "Producto registrado correctamente."
                        );

            } else {

                p.setIdProducto(
                        Integer
                                .parseInt(
                                        txtId
                                                .getText()
                                                .trim()
                                )
                );

                dao.actualizar(
                        p
                );

                LoggerUtil
                        .LOGGER
                        .info(
                                "Producto actualizado: "
                                + p.getNombre()
                        );

                JOptionPane
                        .showMessageDialog(
                                this,
                                "Producto actualizado correctamente."
                        );
            }

            cargar();

            limpiar();

        } catch (Exception e) {

            LoggerUtil
                    .LOGGER
                    .error(
                            "Error al guardar producto",
                            e
                    );

            JOptionPane
                    .showMessageDialog(
                            this,
                            "Error: "
                            + e.getMessage()
                    );
        }
    }

    // =========================
    // EXPORTAR EXCEL
    // =========================
    private void exportarExcel() {

        try {

            JFileChooser chooser =
                    new JFileChooser();

            chooser.setSelectedFile(
                    new File(
                            "productos.xlsx"
                    )
            );

            int opcion =
                    chooser
                            .showSaveDialog(
                                    this
                            );

            if (opcion
                    == JFileChooser
                            .APPROVE_OPTION) {

                String ruta =
                        chooser
                                .getSelectedFile()
                                .getAbsolutePath();

                // Agregar extensión si el usuario no la escribe
                if (!ruta
                        .toLowerCase()
                        .endsWith(
                                ".xlsx"
                        )) {

                    ruta +=
                            ".xlsx";
                }

                ExcelUtil
                        .exportarProductos(
                                dao.listar(""),
                                ruta
                        );

                JOptionPane
                        .showMessageDialog(
                                this,
                                "Excel generado correctamente."
                        );
            }

        } catch (Exception e) {

            LoggerUtil
                    .LOGGER
                    .error(
                            "Error al exportar productos a Excel",
                            e
                    );

            JOptionPane
                    .showMessageDialog(
                            this,
                            "Error al exportar: "
                            + e.getMessage()
                    );
        }
    }
}