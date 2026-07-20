package view;

import dao.ClienteDAO;
import dao.ProductoDAO;
import dao.VentaDAO;
import model.Cliente;
import model.Producto;
import model.VentaItem;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;

import java.util.ArrayList;
import java.util.List;

public class VentasView extends JFrame {

    private final int idUsuario;

    private final ProductoDAO productoDAO = new ProductoDAO();
    private final ClienteDAO clienteDAO = new ClienteDAO();
    private final VentaDAO ventaDAO = new VentaDAO();

    private final JTextField txtCodigoProd = new JTextField(12);
    private final JTextField txtCantidad = new JTextField(5);

    private final JTextField txtDniCliente = new JTextField(10);
    private Cliente clienteSeleccionado = null;

    private final DefaultTableModel model = new DefaultTableModel(
            new Object[]{"Código","Producto","Precio","Cantidad","Subtotal"}, 0) {
        public boolean isCellEditable(int r, int c) { return false; }
    };
    private final JTable table = new JTable(model);

    private final JLabel lblTotal = new JLabel("Total: S/ 0.00");

    private final List<VentaItem> carrito = new ArrayList<>();

    public VentasView(int idUsuario) {
        this.idUsuario = idUsuario;

        setTitle("Ventas");
        setSize(980, 560);
        setLocationRelativeTo(null);

        JPanel north = new JPanel(new GridLayout(2,1,8,8));

        JPanel p1 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        p1.setBorder(BorderFactory.createTitledBorder("Cliente (opcional)"));
        p1.add(new JLabel("DNI:"));
        p1.add(txtDniCliente);
        JButton btnBuscarCli = new JButton("Buscar");
        btnBuscarCli.addActionListener(e -> buscarCliente());
        p1.add(btnBuscarCli);
        JButton btnQuitarCli = new JButton("Quitar");
        btnQuitarCli.addActionListener(e -> { clienteSeleccionado=null; txtDniCliente.setText(""); JOptionPane.showMessageDialog(this,"Cliente removido."); });
        p1.add(btnQuitarCli);

        JPanel p2 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        p2.setBorder(BorderFactory.createTitledBorder("Agregar producto"));
        p2.add(new JLabel("Código:"));
        p2.add(txtCodigoProd);
        p2.add(new JLabel("Cantidad:"));
        txtCantidad.setText("1");
        p2.add(txtCantidad);
        JButton btnAdd = new JButton("Agregar");
        btnAdd.addActionListener(e -> agregarProducto());
        p2.add(btnAdd);

        JButton btnQuitar = new JButton("Quitar ítem");
        btnQuitar.addActionListener(e -> quitarItem());
        p2.add(btnQuitar);

        north.add(p1);
        north.add(p2);

        JScrollPane sp = new JScrollPane(table);

        JPanel south = new JPanel(new BorderLayout());
        lblTotal.setFont(lblTotal.getFont().deriveFont(Font.BOLD, 16f));
        south.add(lblTotal, BorderLayout.WEST);

        JButton btnFinalizar = new JButton("Finalizar venta");
        btnFinalizar.addActionListener(e -> finalizar());
        south.add(btnFinalizar, BorderLayout.EAST);

        setLayout(new BorderLayout(8,8));
        add(north, BorderLayout.NORTH);
        add(sp, BorderLayout.CENTER);
        add(south, BorderLayout.SOUTH);
    }

    private void buscarCliente() {
        String dni = txtDniCliente.getText().trim();
        if (dni.isEmpty()) { JOptionPane.showMessageDialog(this,"Ingrese DNI"); return; }
        Cliente c = clienteDAO.buscarPorDni(dni);
        if (c == null) {
            JOptionPane.showMessageDialog(this,"Cliente no encontrado. Puede registrarlo en el módulo Clientes.");
            clienteSeleccionado = null;
            return;
        }
        clienteSeleccionado = c;
        JOptionPane.showMessageDialog(this,"Cliente: " + c.getApellidos() + ", " + c.getNombres());
    }

    private void agregarProducto() {
        try {
            String cod = txtCodigoProd.getText().trim();
            int cant = Integer.parseInt(txtCantidad.getText().trim());
            if (cod.isEmpty() || cant <= 0) { JOptionPane.showMessageDialog(this, "Código válido y cantidad > 0."); return; }

            Producto p = productoDAO.buscarPorCodigo(cod);
            if (p == null) { JOptionPane.showMessageDialog(this, "Producto no existe."); return; }
            if (!p.isActivo()) { JOptionPane.showMessageDialog(this, "Producto inactivo."); return; }
            if (p.getStock() < cant) { JOptionPane.showMessageDialog(this, "Stock insuficiente. Stock: " + p.getStock()); return; }

            for (VentaItem it : new ArrayList<>(carrito)) {
                if (it.getCodigo().equalsIgnoreCase(cod)) {
                    int nueva = it.getCantidad() + cant;
                    if (p.getStock() < nueva) { JOptionPane.showMessageDialog(this, "Stock insuficiente para sumar. Stock: " + p.getStock()); return; }
                    carrito.remove(it);
                    carrito.add(new VentaItem(p.getCodigo(), p.getNombre(), p.getPrecio(), nueva));
                    refrescarTabla();
                    return;
                }
            }

            carrito.add(new VentaItem(p.getCodigo(), p.getNombre(), p.getPrecio(), cant));
            refrescarTabla();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void quitarItem() {
        int row = table.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this,"Seleccione un ítem."); return; }
        String codigo = model.getValueAt(row,0).toString();
        carrito.removeIf(it -> it.getCodigo().equalsIgnoreCase(codigo));
        refrescarTabla();
    }

    private void refrescarTabla() {
        model.setRowCount(0);
        double total = 0;
        for (VentaItem it : carrito) {
            double sub = it.getSubtotal();
            total += sub;
            model.addRow(new Object[]{it.getCodigo(), it.getNombre(), it.getPrecio(), it.getCantidad(), String.format("%.2f", sub)});
        }
        lblTotal.setText("Total: S/ " + String.format("%.2f", total));
    }

    private void finalizar() {
        try {
            if (carrito.isEmpty()) { JOptionPane.showMessageDialog(this, "Carrito vacío."); return; }
            Integer idCliente = (clienteSeleccionado == null) ? null : clienteSeleccionado.getIdCliente();
            int idVenta = ventaDAO.registrarVenta(idUsuario, idCliente, new ArrayList<>(carrito));
            JOptionPane.showMessageDialog(this, "Venta registrada. N° " + idVenta);

            carrito.clear();
            refrescarTabla();
            txtCodigoProd.setText("");
            txtCantidad.setText("1");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }
}
