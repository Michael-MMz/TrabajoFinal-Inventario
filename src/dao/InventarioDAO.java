package dao;

import model.MovimientoInventario;
import model.Producto;
import storage.Store;
import util.TimeUtil;

public class InventarioDAO {

    private final ProductoDAO productoDAO = new ProductoDAO();

    public void registrarIngreso(String codigoProducto, int cantidad, String motivo) {
        if (cantidad <= 0) throw new RuntimeException("Cantidad debe ser > 0");
        Producto p = productoDAO.buscarPorCodigo(codigoProducto);
        if (p == null) throw new RuntimeException("Producto no existe");
        p.setStock(p.getStock() + cantidad);

        MovimientoInventario m = new MovimientoInventario();
        m.setFecha(TimeUtil.now());
        m.setCodigoProducto(codigoProducto);
        m.setCantidad(cantidad);
        m.setMotivo(motivo == null ? "INGRESO" : motivo);

        Store.data().movimientos.add(m);
        Store.save();
    }
}
