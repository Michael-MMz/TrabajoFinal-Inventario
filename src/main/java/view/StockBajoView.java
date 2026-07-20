package view;

import dao.ProductoDAO;
import model.Producto;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class StockBajoView extends JFrame {

    private final ProductoDAO productoDAO =
            new ProductoDAO();

    private final DefaultTableModel model =
            new DefaultTableModel(
                    new Object[]{
                        "Código",
                        "Producto",
                        "Precio",
                        "Stock",
                        "Estado"
                    }, 0) {

                @Override
                public boolean isCellEditable(
                        int row,
                        int column
                ) {
                    return false;
                }
            };

    private final JTable table =
            new JTable(model);

    private final JLabel lblCantidad =
            new JLabel();

    public StockBajoView() {

        setTitle(
                "Tiendas Mass - Alerta de Stock Bajo"
        );

        setSize(
                800,
                500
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
                        190,
                        120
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

        JPanel textos =
                new JPanel();

        textos.setLayout(
                new BoxLayout(
                        textos,
                        BoxLayout.Y_AXIS
                )
        );

        textos.setOpaque(false);

        JLabel titulo =
                new JLabel(
                        "Alerta de Stock Bajo"
                );

        titulo.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        24
                )
        );

        JLabel subtitulo =
                new JLabel(
                        "Productos que necesitan reposición de inventario"
                );

        subtitulo.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        13
                )
        );

        subtitulo.setForeground(
                new Color(
                        70,
                        70,
                        70
                )
        );

        textos.add(titulo);

        textos.add(
                Box.createVerticalStrut(
                        3
                )
        );

        textos.add(subtitulo);

        header.add(
                textos,
                BorderLayout.WEST
        );

        root.add(
                header,
                BorderLayout.NORTH
        );

        // =========================
        // TABLA
        // =========================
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

        table.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        table.setShowVerticalLines(
                false
        );

        table.setFillsViewportHeight(
                true
        );

        JScrollPane scroll =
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
                        "Productos por reponer"
                )
        );

        panelTabla.add(
                scroll,
                BorderLayout.CENTER
        );

        root.add(
                panelTabla,
                BorderLayout.CENTER
        );

        // =========================
        // PANEL INFERIOR
        // =========================
        JPanel south =
                new JPanel(
                        new BorderLayout()
                );

        south.setOpaque(
                false
        );

        lblCantidad.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        13
                )
        );

        JButton btnActualizar =
                new JButton(
                        "Actualizar"
                );

        btnActualizar.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );

        btnActualizar.addActionListener(
                e -> cargar()
        );

        JButton btnInventario =
                new JButton(
                        "Ir a Inventario"
                );

        btnInventario.setBackground(
                new Color(
                        55,
                        170,
                        90
                )
        );

        btnInventario.setForeground(
                Color.WHITE
        );

        btnInventario.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        13
                )
        );

        btnInventario.setFocusPainted(
                false
        );

        btnInventario.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );

        btnInventario.putClientProperty(
                "JButton.buttonType",
                "roundRect"
        );

        btnInventario.addActionListener(
                e -> new InventarioIngresoView()
                        .setVisible(true)
        );

        JPanel botones =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.RIGHT,
                                10,
                                0
                        )
                );

        botones.setOpaque(
                false
        );

        botones.add(
                btnActualizar
        );

        botones.add(
                btnInventario
        );

        south.add(
                lblCantidad,
                BorderLayout.WEST
        );

        south.add(
                botones,
                BorderLayout.EAST
        );

        root.add(
                south,
                BorderLayout.SOUTH
        );

        setContentPane(
                root
        );

        cargar();
    }

    // =========================
    // CARGAR STOCK BAJO
    // =========================
    private void cargar() {

        List<Producto> productos =
                productoDAO.listar("");

        model.setRowCount(
                0
        );

        int cantidad =
                0;

        for (Producto p : productos) {

            if (p.isActivo()
                    && p.getStock() <= 5) {

                String estado;

                if (p.getStock() == 0) {

                    estado =
                            "SIN STOCK";

                } else {

                    estado =
                            "STOCK BAJO";
                }

                model.addRow(
                        new Object[]{
                            p.getCodigo(),
                            p.getNombre(),
                            String.format(
                                    "S/ %.2f",
                                    p.getPrecio()
                            ),
                            p.getStock(),
                            estado
                        }
                );

                cantidad++;
            }
        }

        lblCantidad.setText(
                "Productos con stock bajo: "
                + cantidad
        );
    }
}