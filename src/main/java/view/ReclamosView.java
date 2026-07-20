package view;

import dao.ReclamoDAO;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ReclamosView extends JFrame {

    private final ReclamoDAO dao = new ReclamoDAO();

    private final JTextField txtFiltro = new JTextField(18);
    private final JTextField txtDni = new JTextField();

    private final JTextArea txtDesc =
            new JTextArea(4, 22);

    private final JComboBox<String> cboEstado =
            new JComboBox<>(
                    new String[]{
                        "REGISTRADO",
                        "EN_PROCESO",
                        "RESUELTO"
                    }
            );

    private final JTextArea txtRespuesta =
            new JTextArea(4, 22);

    private final DefaultTableModel model =
            new DefaultTableModel(
                    new Object[]{
                        "ID",
                        "Fecha",
                        "DNI",
                        "Descripción",
                        "Estado",
                        "Respuesta"
                    }, 0) {

                @Override
                public boolean isCellEditable(int r, int c) {
                    return false;
                }
            };

    private final JTable table =
            new JTable(model);

    public ReclamosView() {

        setTitle(
                "Tiendas Mass - Gestión de Reclamos"
        );

        setSize(
                1200,
                700
        );

        setLocationRelativeTo(null);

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

        headerText.setOpaque(false);

        JLabel lblTitulo =
                new JLabel(
                        "Gestión de Reclamos"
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
                        "Registra, consulta y gestiona los reclamos de los clientes"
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
                Box.createVerticalStrut(3)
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
                                10,
                                10
                        )
                );

        contenido.setOpaque(false);

        // =========================
        // BUSCADOR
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
                        "Buscar reclamo:"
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
                "DNI, descripción o estado"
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

        JButton btnActualizarLista =
                new JButton(
                        "Actualizar lista"
                );

        btnActualizarLista.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );

        btnActualizarLista.addActionListener(
                e -> {
                    txtFiltro.setText("");
                    cargar();
                }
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
                btnActualizarLista
        );

        contenido.add(
                top,
                BorderLayout.NORTH
        );

        // =========================
        // PANEL IZQUIERDO
        // =========================
        JPanel left =
                new JPanel();

        left.setLayout(
                new BoxLayout(
                        left,
                        BoxLayout.Y_AXIS
                )
        );

        left.setBackground(
                Color.WHITE
        );

        left.setBorder(
                new EmptyBorder(
                        15,
                        15,
                        15,
                        15
                )
        );

        // =========================
        // NUEVO RECLAMO
        // =========================
        JPanel panelNuevo =
                new JPanel(
                        new GridBagLayout()
                );

        panelNuevo.setBackground(
                Color.WHITE
        );

        panelNuevo.setBorder(
                BorderFactory.createTitledBorder(
                        "Registrar nuevo reclamo"
                )
        );

        GridBagConstraints c =
                new GridBagConstraints();

        c.insets =
                new Insets(
                        7,
                        7,
                        7,
                        7
                );

        c.anchor =
                GridBagConstraints.WEST;

        c.fill =
                GridBagConstraints.HORIZONTAL;

        // DNI
        JLabel lblDni =
                new JLabel(
                        "DNI (opcional):"
                );

        lblDni.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        13
                )
        );

        c.gridx = 0;
        c.gridy = 0;
        c.weightx = 0;

        panelNuevo.add(
                lblDni,
                c
        );

        c.gridx = 1;
        c.weightx = 1;

        txtDni.setPreferredSize(
                new Dimension(
                        200,
                        35
                )
        );

        txtDni.putClientProperty(
                "JTextField.placeholderText",
                "DNI del cliente"
        );

        panelNuevo.add(
                txtDni,
                c
        );

        // Descripción
        JLabel lblDescripcion =
                new JLabel(
                        "Descripción:"
                );

        lblDescripcion.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        13
                )
        );

        c.gridx = 0;
        c.gridy = 1;
        c.weightx = 0;
        c.anchor = GridBagConstraints.NORTHWEST;

        panelNuevo.add(
                lblDescripcion,
                c
        );

        txtDesc.setLineWrap(
                true
        );

        txtDesc.setWrapStyleWord(
                true
        );

        JScrollPane scrollDesc =
                new JScrollPane(
                        txtDesc
                );

        scrollDesc.setPreferredSize(
                new Dimension(
                        230,
                        90
                )
        );

        c.gridx = 1;
        c.weightx = 1;

        panelNuevo.add(
                scrollDesc,
                c
        );

        // Botón registrar
        JButton btnReg =
                new JButton(
                        "Registrar reclamo"
                );

        btnReg.setBackground(
                new Color(
                        255,
                        214,
                        0
                )
        );

        btnReg.setForeground(
                new Color(
                        30,
                        30,
                        30
                )
        );

        btnReg.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        13
                )
        );

        btnReg.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );

        btnReg.setFocusPainted(
                false
        );

        btnReg.putClientProperty(
                "JButton.buttonType",
                "roundRect"
        );

        btnReg.addActionListener(
                e -> registrar()
        );

        c.gridx = 1;
        c.gridy = 2;
        c.anchor = GridBagConstraints.EAST;

        panelNuevo.add(
                btnReg,
                c
        );

        // =========================
        // GESTIONAR RECLAMO
        // =========================
        JPanel panelGestion =
                new JPanel(
                        new GridBagLayout()
                );

        panelGestion.setBackground(
                Color.WHITE
        );

        panelGestion.setBorder(
                BorderFactory.createTitledBorder(
                        "Gestionar reclamo seleccionado"
                )
        );

        GridBagConstraints g =
                new GridBagConstraints();

        g.insets =
                new Insets(
                        7,
                        7,
                        7,
                        7
                );

        g.anchor =
                GridBagConstraints.WEST;

        g.fill =
                GridBagConstraints.HORIZONTAL;

        // Estado
        JLabel lblEstado =
                new JLabel(
                        "Estado:"
                );

        lblEstado.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        13
                )
        );

        g.gridx = 0;
        g.gridy = 0;
        g.weightx = 0;

        panelGestion.add(
                lblEstado,
                g
        );

        g.gridx = 1;
        g.weightx = 1;

        panelGestion.add(
                cboEstado,
                g
        );

        // Respuesta
        JLabel lblRespuesta =
                new JLabel(
                        "Respuesta:"
                );

        lblRespuesta.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        13
                )
        );

        g.gridx = 0;
        g.gridy = 1;
        g.weightx = 0;
        g.anchor = GridBagConstraints.NORTHWEST;

        panelGestion.add(
                lblRespuesta,
                g
        );

        txtRespuesta.setLineWrap(
                true
        );

        txtRespuesta.setWrapStyleWord(
                true
        );

        JScrollPane scrollRespuesta =
                new JScrollPane(
                        txtRespuesta
                );

        scrollRespuesta.setPreferredSize(
                new Dimension(
                        230,
                        80
                )
        );

        g.gridx = 1;
        g.weightx = 1;

        panelGestion.add(
                scrollRespuesta,
                g
        );

        // Botón actualizar
        JButton btnUpd =
                new JButton(
                        "Actualizar reclamo"
                );

        btnUpd.setBackground(
                new Color(
                        55,
                        170,
                        90
                )
        );

        btnUpd.setForeground(
                Color.WHITE
        );

        btnUpd.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        13
                )
        );

        btnUpd.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );

        btnUpd.setFocusPainted(
                false
        );

        btnUpd.putClientProperty(
                "JButton.buttonType",
                "roundRect"
        );

        btnUpd.addActionListener(
                e -> actualizar()
        );

        g.gridx = 1;
        g.gridy = 2;
        g.anchor = GridBagConstraints.EAST;

        panelGestion.add(
                btnUpd,
                g
        );

        left.add(
                panelNuevo
        );

        left.add(
                Box.createVerticalStrut(
                        15
                )
        );

        left.add(
                panelGestion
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

                                cargarSeleccion();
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
                        "Listado de reclamos"
                )
        );

        panelTabla.add(
                sp,
                BorderLayout.CENTER
        );

        JLabel lblAyuda =
                new JLabel(
                        "Seleccione un reclamo para modificar su estado y respuesta"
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

        // =========================
        // DIVISIÓN
        // =========================
        JSplitPane split =
                new JSplitPane(
                        JSplitPane.HORIZONTAL_SPLIT,
                        left,
                        panelTabla
                );

        split.setResizeWeight(
                0.35
        );

        split.setDividerLocation(
                390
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
    // CARGAR RECLAMOS
    // =========================
    private void cargar() {

        List<ReclamoDAO.ReclamoRow> list =
                dao.listar(
                        txtFiltro.getText()
                );

        model.setRowCount(
                0
        );

        for (ReclamoDAO.ReclamoRow r : list) {

            model.addRow(
                    new Object[]{
                        r.id,
                        r.fecha,
                        r.dni,
                        r.descripcion,
                        r.estado,
                        r.respuesta
                    }
            );
        }
    }

    // =========================
    // REGISTRAR RECLAMO
    // =========================
    private void registrar() {

        String desc =
                txtDesc
                        .getText()
                        .trim();

        if (desc.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Ingrese una descripción."
            );

            return;
        }

        try {

            dao.registrar(
                    txtDni
                            .getText()
                            .trim(),
                    desc
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Reclamo registrado correctamente."
            );

            txtDni.setText(
                    ""
            );

            txtDesc.setText(
                    ""
            );

            cargar();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error: "
                    + e.getMessage()
            );
        }
    }

    // =========================
    // CARGAR SELECCIÓN
    // =========================
    private void cargarSeleccion() {

        int row =
                table
                        .getSelectedRow();

        if (row < 0) {
            return;
        }

        Object estado =
                model.getValueAt(
                        row,
                        4
                );

        if (estado != null) {

            cboEstado.setSelectedItem(
                    estado.toString()
            );
        }

        Object respuesta =
                model.getValueAt(
                        row,
                        5
                );

        txtRespuesta.setText(
                respuesta == null
                        ? ""
                        : respuesta.toString()
        );
    }

    // =========================
    // ACTUALIZAR RECLAMO
    // =========================
    private void actualizar() {

        int row =
                table
                        .getSelectedRow();

        if (row < 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Seleccione un reclamo."
            );

            return;
        }

        try {

            int id =
                    Integer.parseInt(
                            model.getValueAt(
                                    row,
                                    0
                            ).toString()
                    );

            String estado =
                    cboEstado
                            .getSelectedItem()
                            .toString();

            String respuesta =
                    txtRespuesta
                            .getText()
                            .trim();

            dao.actualizarEstado(
                    id,
                    estado,
                    respuesta.isEmpty()
                            ? null
                            : respuesta
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Reclamo actualizado correctamente."
            );

            txtRespuesta.setText("");

            table.clearSelection();

            cargar();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error: "
                    + e.getMessage()
            );
        }
    }
}