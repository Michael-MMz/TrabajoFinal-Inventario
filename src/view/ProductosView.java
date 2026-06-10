package view;

import dao.ProductoDAO;
import model.Producto;
import org.apache.commons.lang3.StringUtils;
import util.LoggerUtil;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import util.ExcelUtil;
import java.io.File;

public class ProductosView extends JFrame {

    private final ProductoDAO dao = new ProductoDAO();

    private final JTextField txtFiltro = new JTextField(18);

    private final JTextField txtId = new JTextField(6);
    private final JTextField txtCodigo = new JTextField(12);
    private final JTextField txtNombre = new JTextField(18);
    private final JTextField txtPrecio = new JTextField(8);
    private final JTextField txtStock = new JTextField(6);
    private final JCheckBox chkActivo = new JCheckBox("Activo", true);

    private final DefaultTableModel model = new DefaultTableModel(
            new Object[]{"ID","Código","Nombre","Precio","Stock","Activo"}, 0) {
        public boolean isCellEditable(int r, int c) { return false; }
    };
    private final JTable table = new JTable(model);

    public ProductosView() {
        setTitle("Producto");
        setSize(920, 520);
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
        
        JButton btnExcel = new JButton("Exportar Excel");
btnExcel.addActionListener(e -> exportarExcel());
top.add(btnExcel);

        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(4,4,4,4);
        c.anchor = GridBagConstraints.WEST;

        c.gridx=0; c.gridy=0; form.add(new JLabel("ID:"), c);
        c.gridx=1; form.add(txtId, c);

        c.gridx=0; c.gridy=1; form.add(new JLabel("Código:"), c);
        c.gridx=1; form.add(txtCodigo, c);

        c.gridx=0; c.gridy=2; form.add(new JLabel("Nombre:"), c);
        c.gridx=1; form.add(txtNombre, c);

        c.gridx=0; c.gridy=3; form.add(new JLabel("Precio:"), c);
        c.gridx=1; form.add(txtPrecio, c);

        c.gridx=0; c.gridy=4; form.add(new JLabel("Stock:"), c);
        c.gridx=1; form.add(txtStock, c);

        c.gridx=1; c.gridy=5; form.add(chkActivo, c);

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
        List<Producto> list = dao.listar(txtFiltro.getText());
        model.setRowCount(0);
        for (Producto p : list) {
            model.addRow(new Object[]{p.getIdProducto(), p.getCodigo(), p.getNombre(),
                    p.getPrecio(), p.getStock(), p.isActivo() ? "SI":"NO"});
        }
    }

    private void seleccionar() {
        int row = table.getSelectedRow();
        if (row < 0) return;

        txtId.setText(model.getValueAt(row,0).toString());
        txtCodigo.setText(model.getValueAt(row,1).toString());
        txtNombre.setText(model.getValueAt(row,2).toString());
        txtPrecio.setText(model.getValueAt(row,3).toString());
        txtStock.setText(model.getValueAt(row,4).toString());
        chkActivo.setSelected("SI".equals(model.getValueAt(row,5).toString()));
    }

    private void limpiar() {
        txtId.setText("");
        txtCodigo.setText("");
        txtNombre.setText("");
        txtPrecio.setText("");
        txtStock.setText("0");
        chkActivo.setSelected(true);
        table.clearSelection();
    }

    private void guardar() {
    try {

        String codigo = txtCodigo.getText().trim();
        String nombre = txtNombre.getText().trim();

        if (StringUtils.isBlank(codigo) || StringUtils.isBlank(nombre)) {
            JOptionPane.showMessageDialog(
                    this,
                    "Código y nombre son obligatorios."
            );
            return;
        }

        double precio = Double.parseDouble(txtPrecio.getText().trim());
        int stock = Integer.parseInt(txtStock.getText().trim());

        Producto p = new Producto();
        p.setCodigo(codigo);
        p.setNombre(nombre);
        p.setPrecio(precio);
        p.setStock(stock);
        p.setActivo(chkActivo.isSelected());

        if (StringUtils.isBlank(txtId.getText())) {

            dao.insertar(p);
            LoggerUtil.LOGGER.info(
        "Producto registrado: " + p.getNombre()
);

            JOptionPane.showMessageDialog(
                    this,
                    "Producto registrado."
            );

        } else {

            p.setIdProducto(
                    Integer.parseInt(txtId.getText().trim())
            );

            dao.actualizar(p);
            LoggerUtil.LOGGER.info(
        "Producto actualizado: " + p.getNombre()
);

            JOptionPane.showMessageDialog(
                    this,
                    "Producto actualizado."
            );
        }

        cargar();
        limpiar();

    } catch (Exception e) {
        LoggerUtil.LOGGER.error(
        "Error al guardar producto",
        e
);

        JOptionPane.showMessageDialog(
                this,
                "Error: " + e.getMessage()
        );
    }
}
    private void exportarExcel() {

    try {

        JFileChooser chooser =
                new JFileChooser();

        chooser.setSelectedFile(
                new File("productos.xlsx")
        );

        int opcion =
                chooser.showSaveDialog(this);

        if(opcion == JFileChooser.APPROVE_OPTION){

            ExcelUtil.exportarProductos(
                    dao.listar(""),
                    chooser.getSelectedFile()
                            .getAbsolutePath()
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Excel generado correctamente."
            );
        }

    } catch (Exception e) {

        JOptionPane.showMessageDialog(
                this,
                "Error al exportar: " +
                        e.getMessage()
        );
    }
}
}
