package view;

import dao.ReporteDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ReportesView extends JFrame {

    private final ReporteDAO dao = new ReporteDAO();

    private final JTextField txtDesde = new JTextField(16);
    private final JTextField txtHasta = new JTextField(16);

    private final DefaultTableModel model = new DefaultTableModel(
            new Object[]{"ID Venta","Fecha","Total","Cliente","Usuario"}, 0) {
        public boolean isCellEditable(int r, int c) { return false; }
    };
    private final JTable table = new JTable(model);

    public ReportesView() {
        setTitle("Reportes - Ventas por rango");
        setSize(980, 520);
        setLocationRelativeTo(null);

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.add(new JLabel("Desde (yyyy-MM-dd HH:mm:ss):"));
        txtDesde.setText("2000-01-01 00:00:00");
        top.add(txtDesde);
        top.add(new JLabel("Hasta:"));
        txtHasta.setText("2100-01-01 00:00:00");
        top.add(txtHasta);

        JButton btn = new JButton("Generar");
        btn.addActionListener(e -> cargar());
        top.add(btn);

        JScrollPane sp = new JScrollPane(table);

        setLayout(new BorderLayout(8,8));
        add(top, BorderLayout.NORTH);
        add(sp, BorderLayout.CENTER);
    }

    private void cargar() {
        try {
            List<ReporteDAO.VentaReporteRow> list = dao.ventasPorRango(txtDesde.getText().trim(), txtHasta.getText().trim());
            model.setRowCount(0);
            for (ReporteDAO.VentaReporteRow r : list) {
                model.addRow(new Object[]{r.idVenta, r.fecha, r.total, r.cliente, r.usuario});
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }
}
