package dao;

import model.Producto;
import model.Venta;
import model.VentaItem;
import storage.Store;
import util.TimeUtil;

import java.util.List;

public class VentaDAO {

    private final ProductoDAO productoDAO = new ProductoDAO();

    public int registrarVenta(int idUsuario, Integer idCliente, List<VentaItem> items) {
        if (items == null || items.isEmpty()) throw new RuntimeException("Carrito vacío");

        for (VentaItem it : items) {
            Producto p = productoDAO.buscarPorCodigo(it.getCodigo());
            if (p == null) throw new RuntimeException("Producto no existe: " + it.getCodigo());
            if (!p.isActivo()) throw new RuntimeException("Producto inactivo: " + it.getCodigo());
            if (p.getStock() < it.getCantidad()) throw new RuntimeException("Stock insuficiente: " + it.getCodigo());
        }
        for (VentaItem it : items) {
            Producto p = productoDAO.buscarPorCodigo(it.getCodigo());
            p.setStock(p.getStock() - it.getCantidad());
        }

        Venta v = new Venta();
        Store.Data d = Store.data();
        v.setIdVenta(d.nextVentaId++);
        v.setFecha(TimeUtil.now());
        v.setIdUsuario(idUsuario);
        v.setIdCliente(idCliente);

        double total = 0;
        for (VentaItem it : items) total += it.getSubtotal();
        v.setTotal(total);
        v.setItems(items);

        d.ventas.add(v);
        Store.save();
        return v.getIdVenta();
    }
}
