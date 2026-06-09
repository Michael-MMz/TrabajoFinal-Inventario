package view;

import javax.swing.*;
import java.awt.*;

public class MenuView extends JFrame {

    public MenuView(int idUsuario, String usuario, String rol) {
        setTitle("Tiendas Mass - Menú (" + rol + ")");
        setSize(760, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel root = new JPanel(new BorderLayout(10,10));
        root.setBorder(BorderFactory.createEmptyBorder(12,12,12,12));

        JLabel header = new JLabel("Bienvenido: " + usuario + " | Rol: " + rol);
        header.setFont(header.getFont().deriveFont(Font.BOLD, 14f));
        root.add(header, BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridLayout(2,3,10,10));

        JButton btnProductos = new JButton("Productos");
        JButton btnClientes  = new JButton("Clientes");
        JButton btnVentas    = new JButton("Ventas");
        JButton btnInventario= new JButton("Inventario (Ingreso)");
        JButton btnReclamos  = new JButton("Reclamos");
        JButton btnReportes  = new JButton("Reportes");

        btnProductos.addActionListener(e -> new ProductosView().setVisible(true));
        btnClientes.addActionListener(e -> new ClientesView().setVisible(true));
        btnVentas.addActionListener(e -> new VentasView(idUsuario).setVisible(true));
        btnInventario.addActionListener(e -> new InventarioIngresoView().setVisible(true));
        btnReclamos.addActionListener(e -> new ReclamosView().setVisible(true));
        btnReportes.addActionListener(e -> new ReportesView().setVisible(true));

        if ("CAJERO".equalsIgnoreCase(rol)) {
            btnInventario.setEnabled(false);
            btnReportes.setEnabled(false);
            btnProductos.setEnabled(false);
        }
        if ("REPOSICION".equalsIgnoreCase(rol)) {
            btnVentas.setEnabled(false);
            btnReportes.setEnabled(false);
        }

        grid.add(btnVentas);
        grid.add(btnProductos);
        grid.add(btnClientes);
        grid.add(btnInventario);
        grid.add(btnReclamos);
        grid.add(btnReportes);

        root.add(grid, BorderLayout.CENTER);

        JButton btnSalir = new JButton("Cerrar sesión");
        btnSalir.addActionListener(e -> { new LoginView().setVisible(true); dispose(); });

        JPanel south = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        south.add(btnSalir);
        root.add(south, BorderLayout.SOUTH);

        setContentPane(root);
    }
}
