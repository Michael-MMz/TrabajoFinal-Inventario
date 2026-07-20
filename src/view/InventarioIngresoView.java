package view;

import dao.InventarioDAO;
import dao.ProductoDAO;
import model.Producto;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class InventarioIngresoView extends JFrame {

    private final ProductoDAO productoDAO = new ProductoDAO();
    private final InventarioDAO inventarioDAO = new InventarioDAO();

    private final JTextField txtFiltro = new JTextField(18);

    private final DefaultTableModel model = new DefaultTableModel(
            new Object[]{"Código","Nombre","Precio","Stock","Activo"}, 0) {
        public boolean isCellEditable(int r, int c) { return false; }
    };
    private final JTable table = new JTable(model);

    private final JTextField txtCantidad = new JTextField(6);
    private final JTextField txtMotivo = new JTextField(18);

    public InventarioIngresoView() {
        setTitle("Inventario - Ingreso");
        setSize(920, 520);
        setLocationRelativeTo(null);

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.add(new JLabel("Buscar producto:"));
        top.add(txtFiltro);
        JButton btnBuscar = new JButton("Buscar");
        btnBuscar.addActionListener(e -> cargar());
        top.add(btnBuscar);

        JScrollPane sp = new JScrollPane(table);

        JPanel south = new JPanel(new FlowLayout(FlowLayout.LEFT));
        south.add(new JLabel("Cantidad:"));
        south.add(txtCantidad);
        south.add(new JLabel("Motivo:"));
        south.add(txtMotivo);
        JButton btnIngreso = new JButton("Registrar ingreso");
        btnIngreso.addActionListener(e -> registrarIngreso());
        south.add(btnIngreso);

        setLayout(new BorderLayout(8,8));
        add(top, BorderLayout.NORTH);
        add(sp, BorderLayout.CENTER);
        add(south, BorderLayout.SOUTH);

        cargar();
    }

    private void cargar() {
        List<Producto> list = productoDAO.listar(txtFiltro.getText());
        model.setRowCount(0);
        for (Producto p : list) {
            model.addRow(new Object[]{p.getCodigo(), p.getNombre(), p.getPrecio(), p.getStock(), p.isActivo()?"SI":"NO"});
        }
    }

    private void registrarIngreso() {
        try {
            int row = table.getSelectedRow();
            if (row < 0) { JOptionPane.showMessageDialog(this, "Seleccione un producto."); return; }
            String codigo = model.getValueAt(row,0).toString();
            int cant = Integer.parseInt(txtCantidad.getText().trim());
            String motivo = txtMotivo.getText().trim();
            if (motivo.isEmpty()) motivo = "INGRESO";
            inventarioDAO.registrarIngreso(codigo, cant, motivo);
            JOptionPane.showMessageDialog(this, "Ingreso registrado.");
            txtCantidad.setText("");
            txtMotivo.setText("");
            cargar();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }
}
