package view;

import dao.ReclamoDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ReclamosView extends JFrame {

    private final ReclamoDAO dao = new ReclamoDAO();

    private final JTextField txtFiltro = new JTextField(18);

    private final JTextField txtDni = new JTextField(10);
    private final JTextArea txtDesc = new JTextArea(4, 22);

    private final JComboBox<String> cboEstado = new JComboBox<>(new String[]{"REGISTRADO","EN_PROCESO","RESUELTO"});
    private final JTextArea txtRespuesta = new JTextArea(3, 22);

    private final DefaultTableModel model = new DefaultTableModel(
            new Object[]{"ID","Fecha","DNI","Descripción","Estado","Respuesta"}, 0) {
        public boolean isCellEditable(int r, int c) { return false; }
    };
    private final JTable table = new JTable(model);

    public ReclamosView() {
        setTitle("Reclamos");
        setSize(1100, 560);
        setLocationRelativeTo(null);

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.add(new JLabel("Buscar:"));
        top.add(txtFiltro);
        JButton btnBuscar = new JButton("Buscar");
        btnBuscar.addActionListener(e -> cargar());
        top.add(btnBuscar);

        JPanel left = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(4,4,4,4);
        c.anchor = GridBagConstraints.WEST;

        c.gridx=0; c.gridy=0; left.add(new JLabel("DNI (opcional):"), c);
        c.gridx=1; left.add(txtDni, c);

        c.gridx=0; c.gridy=1; left.add(new JLabel("Descripción:"), c);
        c.gridx=1;
        txtDesc.setLineWrap(true);
        txtDesc.setWrapStyleWord(true);
        left.add(new JScrollPane(txtDesc), c);

        JButton btnReg = new JButton("Registrar reclamo");
        btnReg.addActionListener(e -> registrar());
        c.gridx=1; c.gridy=2;
        left.add(btnReg, c);

        c.gridx=0; c.gridy=3; left.add(new JSeparator(), c);

        c.gridx=0; c.gridy=4; left.add(new JLabel("Estado:"), c);
        c.gridx=1; left.add(cboEstado, c);

        c.gridx=0; c.gridy=5; left.add(new JLabel("Respuesta:"), c);
        c.gridx=1;
        txtRespuesta.setLineWrap(true);
        txtRespuesta.setWrapStyleWord(true);
        left.add(new JScrollPane(txtRespuesta), c);

        JButton btnUpd = new JButton("Actualizar reclamo seleccionado");
        btnUpd.addActionListener(e -> actualizar());
        c.gridx=1; c.gridy=6;
        left.add(btnUpd, c);

        JScrollPane sp = new JScrollPane(table);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) cargarSeleccion();
        });

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, left, sp);
        split.setResizeWeight(0.35);

        setLayout(new BorderLayout(8,8));
        add(top, BorderLayout.NORTH);
        add(split, BorderLayout.CENTER);

        cargar();
    }

    private void cargar() {
        List<ReclamoDAO.ReclamoRow> list = dao.listar(txtFiltro.getText());
        model.setRowCount(0);
        for (ReclamoDAO.ReclamoRow r : list) {
            model.addRow(new Object[]{r.id, r.fecha, r.dni, r.descripcion, r.estado, r.respuesta});
        }
    }

    private void registrar() {
        String desc = txtDesc.getText().trim();
        if (desc.isEmpty()) { JOptionPane.showMessageDialog(this, "Ingrese descripción."); return; }
        dao.registrar(txtDni.getText().trim(), desc);
        JOptionPane.showMessageDialog(this, "Reclamo registrado.");
        txtDni.setText("");
        txtDesc.setText("");
        cargar();
    }

    private void cargarSeleccion() {
        int row = table.getSelectedRow();
        if (row < 0) return;
        String estado = model.getValueAt(row, 4).toString();
        cboEstado.setSelectedItem(estado);
        Object resp = model.getValueAt(row, 5);
        txtRespuesta.setText(resp == null ? "" : resp.toString());
    }

    private void actualizar() {
        int row = table.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this, "Seleccione un reclamo."); return; }
        int id = Integer.parseInt(model.getValueAt(row,0).toString());
        String estado = cboEstado.getSelectedItem().toString();
        String resp = txtRespuesta.getText().trim();
        dao.actualizarEstado(id, estado, resp.isEmpty()?null:resp);
        JOptionPane.showMessageDialog(this, "Actualizado.");
        cargar();
    }
}
