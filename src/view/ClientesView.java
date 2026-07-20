package view;

import dao.ClienteDAO;
import model.Cliente;
import com.google.common.base.Strings;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ClientesView extends JFrame {

    private final ClienteDAO dao = new ClienteDAO();

    private final JTextField txtFiltro = new JTextField(18);

    private final JTextField txtId = new JTextField(6);
    private final JTextField txtDni = new JTextField(10);
    private final JTextField txtNombres = new JTextField(18);
    private final JTextField txtApellidos = new JTextField(18);
    private final JTextField txtTelefono = new JTextField(12);
    private final JTextField txtDireccion = new JTextField(18);
    private final JCheckBox chkActivo = new JCheckBox("Activo", true);

    private final DefaultTableModel model = new DefaultTableModel(
            new Object[]{"ID","DNI","Nombres","Apellidos","Teléfono","Dirección","Activo"}, 0) {
        public boolean isCellEditable(int r, int c) { return false; }
    };
    private final JTable table = new JTable(model);

    public ClientesView() {
        setTitle("Clientes");
        setSize(980, 520);
        setLocationRelativeTo(null);

        txtId.setEditable(false);

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.add(new JLabel("Buscar:"));
        top.add(txtFiltro);
        JButton btnBuscar = new JButton("Buscar");
        btnBuscar.addActionListener(e -> cargar());
        top.add(btnBuscar);

        JButton btnNuevo = new JButton("Nuevo");
        btnNuevo.addActionListener(e -> limpiar());
        top.add(btnNuevo);

        JButton btnGuardar = new JButton("Guardar");
        btnGuardar.addActionListener(e -> guardar());
        top.add(btnGuardar);

        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(4,4,4,4);
        c.anchor = GridBagConstraints.WEST;

        int y=0;
        c.gridx=0; c.gridy=y; form.add(new JLabel("ID:"), c);
        c.gridx=1; form.add(txtId, c);

        y++;
        c.gridx=0; c.gridy=y; form.add(new JLabel("DNI:"), c);
        c.gridx=1; form.add(txtDni, c);

        y++;
        c.gridx=0; c.gridy=y; form.add(new JLabel("Nombres:"), c);
        c.gridx=1; form.add(txtNombres, c);

        y++;
        c.gridx=0; c.gridy=y; form.add(new JLabel("Apellidos:"), c);
        c.gridx=1; form.add(txtApellidos, c);

        y++;
        c.gridx=0; c.gridy=y; form.add(new JLabel("Teléfono:"), c);
        c.gridx=1; form.add(txtTelefono, c);

        y++;
        c.gridx=0; c.gridy=y; form.add(new JLabel("Dirección:"), c);
        c.gridx=1; form.add(txtDireccion, c);

        y++;
        c.gridx=1; c.gridy=y; form.add(chkActivo, c);

        JScrollPane sp = new JScrollPane(table);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) seleccionar();
        });

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, form, sp);
        split.setResizeWeight(0.35);

        setLayout(new BorderLayout(8,8));
        add(top, BorderLayout.NORTH);
        add(split, BorderLayout.CENTER);

        cargar();
    }

    private void cargar() {
        List<Cliente> list = dao.listar(txtFiltro.getText());
        model.setRowCount(0);
        for (Cliente c : list) {
            model.addRow(new Object[]{c.getIdCliente(), c.getDni(), c.getNombres(), c.getApellidos(),
                    c.getTelefono(), c.getDireccion(), c.isActivo()?"SI":"NO"});
        }
    }

    private void seleccionar() {
        int row = table.getSelectedRow();
        if (row < 0) return;

        txtId.setText(model.getValueAt(row,0).toString());
        txtDni.setText(model.getValueAt(row,1).toString());
        txtNombres.setText(model.getValueAt(row,2).toString());
        txtApellidos.setText(model.getValueAt(row,3).toString());
        Object t = model.getValueAt(row,4);
        Object d = model.getValueAt(row,5);
        txtTelefono.setText(t==null? "": t.toString());
        txtDireccion.setText(d==null? "": d.toString());
        chkActivo.setSelected("SI".equals(model.getValueAt(row,6).toString()));
    }

    private void limpiar() {
        txtId.setText("");
        txtDni.setText("");
        txtNombres.setText("");
        txtApellidos.setText("");
        txtTelefono.setText("");
        txtDireccion.setText("");
        chkActivo.setSelected(true);
        table.clearSelection();
    }

    private void guardar() {
        try {
            String dni = txtDni.getText().trim();
            String nombres = txtNombres.getText().trim();
            String apellidos = txtApellidos.getText().trim();

            if (Strings.isNullOrEmpty(dni)
        || Strings.isNullOrEmpty(nombres)
        || Strings.isNullOrEmpty(apellidos)) {

    JOptionPane.showMessageDialog(
            this,
            "DNI, nombres y apellidos son obligatorios."
    );
    return;
}

            Cliente c = new Cliente();
            c.setDni(dni);
            c.setNombres(nombres);
            c.setApellidos(apellidos);
            c.setTelefono(
        Strings.nullToEmpty(txtTelefono.getText()).trim()
);

c.setDireccion(
        Strings.nullToEmpty(txtDireccion.getText()).trim()
);
            c.setActivo(chkActivo.isSelected());

            if (txtId.getText().trim().isEmpty()) {
                dao.insertar(c);
                JOptionPane.showMessageDialog(this, "Cliente registrado.");
            } else {
                c.setIdCliente(Integer.parseInt(txtId.getText().trim()));
                dao.actualizar(c);
                JOptionPane.showMessageDialog(this, "Cliente actualizado.");
            }

            cargar();
            limpiar();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }
}
