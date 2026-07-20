package view;

import dao.ClienteDAO;
import model.Cliente;
import com.google.common.base.Strings;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ClientesView extends JFrame {

    private final ClienteDAO dao = new ClienteDAO();

    private final JTextField txtFiltro = new JTextField(18);

    private final JTextField txtId = new JTextField();
    private final JTextField txtDni = new JTextField();
    private final JTextField txtNombres = new JTextField();
    private final JTextField txtApellidos = new JTextField();
    private final JTextField txtTelefono = new JTextField();
    private final JTextField txtDireccion = new JTextField();

    private final JCheckBox chkActivo =
            new JCheckBox("Cliente activo", true);

    private final DefaultTableModel model =
            new DefaultTableModel(
                    new Object[]{
                        "ID",
                        "DNI",
                        "Nombres",
                        "Apellidos",
                        "Teléfono",
                        "Dirección",
                        "Activo"
                    }, 0) {

                @Override
                public boolean isCellEditable(int r, int c) {
                    return false;
                }
            };

    private final JTable table =
            new JTable(model);

    public ClientesView() {

        setTitle(
                "Tiendas Mass - Gestión de Clientes"
        );

        setSize(
                1100,
                650
        );

        setLocationRelativeTo(null);

        setDefaultCloseOperation(
                DISPOSE_ON_CLOSE
        );

        txtId.setEditable(false);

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

        headerText.setOpaque(false);

        JLabel lblTitulo =
                new JLabel(
                        "Gestión de Clientes"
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
                        "Administra la información de los clientes registrados"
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
        JPanel contenido =
                new JPanel(
                        new BorderLayout(
                                10,
                                10
                        )
                );

        contenido.setOpaque(false);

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
                        "Buscar cliente:"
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
                "DNI, nombres o apellidos"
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
                        "Nuevo cliente"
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

        btnGuardar.setFocusPainted(false);

        btnGuardar.putClientProperty(
                "JButton.buttonType",
                "roundRect"
        );

        btnGuardar.addActionListener(
                e -> guardar()
        );

        top.add(lblBuscar);
        top.add(txtFiltro);
        top.add(btnBuscar);
        top.add(btnNuevo);
        top.add(btnGuardar);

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
                BorderFactory.createTitledBorder(
                        "Datos del cliente"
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

        agregarCampo(
                form,
                c,
                0,
                "ID:",
                txtId
        );

        agregarCampo(
                form,
                c,
                1,
                "DNI:",
                txtDni
        );

        agregarCampo(
                form,
                c,
                2,
                "Nombres:",
                txtNombres
        );

        agregarCampo(
                form,
                c,
                3,
                "Apellidos:",
                txtApellidos
        );

        agregarCampo(
                form,
                c,
                4,
                "Teléfono:",
                txtTelefono
        );

        agregarCampo(
                form,
                c,
                5,
                "Dirección:",
                txtDireccion
        );

        c.gridx = 1;
        c.gridy = 6;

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

        table.setRowHeight(30);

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
                BorderFactory.createTitledBorder(
                        "Listado de clientes"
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
                0.32
        );

        split.setDividerLocation(
                320
        );

        split.setBorder(null);

        contenido.add(
                split,
                BorderLayout.CENTER
        );

        root.add(
                contenido,
                BorderLayout.CENTER
        );

        setContentPane(root);

        cargar();
    }

    // =========================
    // AGREGAR CAMPO
    // =========================
    private void agregarCampo(
            JPanel panel,
            GridBagConstraints c,
            int fila,
            String texto,
            JTextField campo
    ) {

        JLabel label =
                new JLabel(texto);

        label.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        13
                )
        );

        c.gridx = 0;
        c.gridy = fila;
        c.weightx = 0;

        panel.add(
                label,
                c
        );

        c.gridx = 1;
        c.weightx = 1;

        campo.setPreferredSize(
                new Dimension(
                        180,
                        35
                )
        );

        panel.add(
                campo,
                c
        );
    }

    // =========================
    // CARGAR CLIENTES
    // =========================
    private void cargar() {

        List<Cliente> list =
                dao.listar(
                        txtFiltro.getText()
                );

        model.setRowCount(0);

        for (Cliente cliente : list) {

            model.addRow(
                    new Object[]{
                        cliente.getIdCliente(),
                        cliente.getDni(),
                        cliente.getNombres(),
                        cliente.getApellidos(),
                        cliente.getTelefono(),
                        cliente.getDireccion(),
                        cliente.isActivo()
                                ? "SI"
                                : "NO"
                    }
            );
        }
    }

    // =========================
    // SELECCIONAR CLIENTE
    // =========================
    private void seleccionar() {

        int row =
                table.getSelectedRow();

        if (row < 0) {
            return;
        }

        txtId.setText(
                model.getValueAt(
                        row,
                        0
                ).toString()
        );

        txtDni.setText(
                model.getValueAt(
                        row,
                        1
                ).toString()
        );

        txtNombres.setText(
                model.getValueAt(
                        row,
                        2
                ).toString()
        );

        txtApellidos.setText(
                model.getValueAt(
                        row,
                        3
                ).toString()
        );

        Object telefono =
                model.getValueAt(
                        row,
                        4
                );

        Object direccion =
                model.getValueAt(
                        row,
                        5
                );

        txtTelefono.setText(
                telefono == null
                        ? ""
                        : telefono.toString()
        );

        txtDireccion.setText(
                direccion == null
                        ? ""
                        : direccion.toString()
        );

        chkActivo.setSelected(
                "SI".equals(
                        model.getValueAt(
                                row,
                                6
                        ).toString()
                )
        );
    }

    // =========================
    // LIMPIAR FORMULARIO
    // =========================
    private void limpiar() {

        txtId.setText("");
        txtDni.setText("");
        txtNombres.setText("");
        txtApellidos.setText("");
        txtTelefono.setText("");
        txtDireccion.setText("");

        chkActivo.setSelected(
                true
        );

        table.clearSelection();

        txtDni.requestFocus();
    }

    // =========================
    // GUARDAR CLIENTE
    // =========================
    private void guardar() {

        try {

            String dni =
                    txtDni
                            .getText()
                            .trim();

            String nombres =
                    txtNombres
                            .getText()
                            .trim();

            String apellidos =
                    txtApellidos
                            .getText()
                            .trim();

            if (Strings.isNullOrEmpty(dni)
                    || Strings.isNullOrEmpty(nombres)
                    || Strings.isNullOrEmpty(apellidos)) {

                JOptionPane.showMessageDialog(
                        this,
                        "DNI, nombres y apellidos son obligatorios."
                );

                return;
            }

            Cliente cliente =
                    new Cliente();

            cliente.setDni(dni);

            cliente.setNombres(
                    nombres
            );

            cliente.setApellidos(
                    apellidos
            );

            cliente.setTelefono(
                    Strings
                            .nullToEmpty(
                                    txtTelefono
                                            .getText()
                            )
                            .trim()
            );

            cliente.setDireccion(
                    Strings
                            .nullToEmpty(
                                    txtDireccion
                                            .getText()
                            )
                            .trim()
            );

            cliente.setActivo(
                    chkActivo
                            .isSelected()
            );

            if (txtId
                    .getText()
                    .trim()
                    .isEmpty()) {

                dao.insertar(
                        cliente
                );

                JOptionPane.showMessageDialog(
                        this,
                        "Cliente registrado correctamente."
                );

            } else {

                cliente.setIdCliente(
                        Integer.parseInt(
                                txtId
                                        .getText()
                                        .trim()
                        )
                );

                dao.actualizar(
                        cliente
                );

                JOptionPane.showMessageDialog(
                        this,
                        "Cliente actualizado correctamente."
                );
            }

            cargar();

            limpiar();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error: "
                    + e.getMessage()
            );
        }
    }
}