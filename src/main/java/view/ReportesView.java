package view;

import dao.ReporteDAO;
import util.ExcelUtil;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class ReportesView extends JFrame {

    private final ReporteDAO dao =
            new ReporteDAO();

    private final JTextField txtDesde =
            new JTextField(16);

    private final JTextField txtHasta =
            new JTextField(16);

    private final JLabel lblCantidad =
            new JLabel("Ventas encontradas: 0");

    private final JLabel lblTotal =
            new JLabel("Total vendido: S/ 0.00");

    // Guarda el último reporte generado
    private List<ReporteDAO.VentaReporteRow> reporteActual =
            new ArrayList<>();

    private final DefaultTableModel model =
            new DefaultTableModel(
                    new Object[]{
                        "ID Venta",
                        "Fecha",
                        "Total",
                        "Cliente",
                        "Usuario"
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

    public ReportesView() {

        setTitle(
                "Tiendas Mass - Reportes de Ventas"
        );

        setSize(
                1100,
                650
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
                        "Reportes de Ventas"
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
                        "Consulta y exporta las ventas registradas por rango de fechas"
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
        // FILTRO
        // =========================
        JPanel top =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.LEFT,
                                10,
                                12
                        )
                );

        top.setBackground(
                Color.WHITE
        );

        top.setBorder(
                BorderFactory.createTitledBorder(
                        "Rango de fechas"
                )
        );

        JLabel lblDesde =
                new JLabel(
                        "Desde:"
                );

        lblDesde.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        13
                )
        );

        txtDesde.setText(
                "2000-01-01 00:00:00"
        );

        txtDesde.setToolTipText(
                "Formato: yyyy-MM-dd HH:mm:ss"
        );

        JLabel lblHasta =
                new JLabel(
                        "Hasta:"
                );

        lblHasta.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        13
                )
        );

        txtHasta.setText(
                "2100-01-01 00:00:00"
        );

        txtHasta.setToolTipText(
                "Formato: yyyy-MM-dd HH:mm:ss"
        );

        // =========================
        // BOTÓN GENERAR
        // =========================
        JButton btnGenerar =
                new JButton(
                        "Generar reporte"
                );

        btnGenerar.setBackground(
                new Color(
                        255,
                        214,
                        0
                )
        );

        btnGenerar.setForeground(
                new Color(
                        30,
                        30,
                        30
                )
        );

        btnGenerar.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        13
                )
        );

        btnGenerar.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );

        btnGenerar.setFocusPainted(
                false
        );

        btnGenerar.putClientProperty(
                "JButton.buttonType",
                "roundRect"
        );

        btnGenerar.addActionListener(
                e -> cargar()
        );

        // =========================
        // BOTÓN EXPORTAR EXCEL
        // =========================
        JButton btnExcel =
                new JButton(
                        "Exportar Excel"
                );

        btnExcel.setBackground(
                new Color(
                        55,
                        170,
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

        btnExcel.setFocusPainted(
                false
        );

        btnExcel.putClientProperty(
                "JButton.buttonType",
                "roundRect"
        );

        btnExcel.addActionListener(
                e -> exportarExcel()
        );

        top.add(
                lblDesde
        );

        top.add(
                txtDesde
        );

        top.add(
                lblHasta
        );

        top.add(
                txtHasta
        );

        top.add(
                btnGenerar
        );

        top.add(
                btnExcel
        );

        contenido.add(
                top,
                BorderLayout.NORTH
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
                        "Resultados del reporte"
                )
        );

        panelTabla.add(
                sp,
                BorderLayout.CENTER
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
        // RESUMEN INFERIOR
        // =========================
        JPanel south =
                new JPanel(
                        new BorderLayout(
                                20,
                                10
                        )
                );

        south.setBackground(
                Color.WHITE
        );

        south.setBorder(
                new EmptyBorder(
                        15,
                        20,
                        15,
                        20
                )
        );

        lblCantidad.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        14
                )
        );

        lblTotal.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        20
                )
        );

        lblTotal.setForeground(
                new Color(
                        40,
                        140,
                        70
                )
        );

        south.add(
                lblCantidad,
                BorderLayout.WEST
        );

        south.add(
                lblTotal,
                BorderLayout.EAST
        );

        root.add(
                south,
                BorderLayout.SOUTH
        );

        setContentPane(
                root
        );
    }

    // =========================
    // GENERAR REPORTE
    // =========================
    private void cargar() {

        try {

            String desde =
                    txtDesde
                            .getText()
                            .trim();

            String hasta =
                    txtHasta
                            .getText()
                            .trim();

            if (desde.isEmpty()
                    || hasta.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Ingrese ambas fechas."
                );

                return;
            }

            reporteActual =
                    dao.ventasPorRango(
                            desde,
                            hasta
                    );

            model.setRowCount(
                    0
            );

            double totalVentas =
                    0;

            for (ReporteDAO.VentaReporteRow r
                    : reporteActual) {

                model.addRow(
                        new Object[]{
                            r.idVenta,
                            r.fecha,
                            String.format(
                                    "S/ %.2f",
                                    r.total
                            ),
                            r.cliente,
                            r.usuario
                        }
                );

                totalVentas +=
                        r.total;
            }

            lblCantidad.setText(
                    "Ventas encontradas: "
                    + reporteActual.size()
            );

            lblTotal.setText(
                    "Total vendido: S/ "
                    + String.format(
                            "%.2f",
                            totalVentas
                    )
            );

            if (reporteActual.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "No se encontraron ventas en el rango seleccionado."
                );
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error al generar el reporte: "
                    + e.getMessage()
            );
        }
    }

    // =========================
    // EXPORTAR EXCEL
    // =========================
    private void exportarExcel() {

        try {

            if (reporteActual == null
                    || reporteActual.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Primero genere un reporte con ventas."
                );

                return;
            }

            JFileChooser chooser =
                    new JFileChooser();

            chooser.setSelectedFile(
                    new File(
                            "reporte_ventas.xlsx"
                    )
            );

            int opcion =
                    chooser.showSaveDialog(
                            this
                    );

            if (opcion
                    == JFileChooser.APPROVE_OPTION) {

                String ruta =
                        chooser
                                .getSelectedFile()
                                .getAbsolutePath();

                if (!ruta
                        .toLowerCase()
                        .endsWith(".xlsx")) {

                    ruta +=
                            ".xlsx";
                }

                ExcelUtil.exportarReporteVentas(
                        reporteActual,
                        ruta
                );

                JOptionPane.showMessageDialog(
                        this,
                        "Reporte Excel generado correctamente."
                );
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error al exportar el reporte: "
                    + e.getMessage()
            );
        }
    }
}