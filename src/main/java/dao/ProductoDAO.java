package dao;

import model.Producto;
import storage.Store;

import java.util.*;
import java.util.stream.Collectors;

public class ProductoDAO {

    public List<Producto> listar(String filtro) {
        Store.init();
        String f = (filtro == null) ? "" : filtro.trim().toLowerCase();
        return Store.data().productos.stream()
                .filter(p -> f.isEmpty() || p.getCodigo().toLowerCase().contains(f) || p.getNombre().toLowerCase().contains(f))
                .sorted(Comparator.comparing(Producto::getIdProducto))
                .collect(Collectors.toList());
    }

    public Producto buscarPorCodigo(String codigo) {
        Store.init();
        for (Producto p : Store.data().productos) {
            if (p.getCodigo().equalsIgnoreCase(codigo)) return p;
        }
        return null;
    }

    public void insertar(Producto p) {
        Store.Data d = Store.data();
        if (buscarPorCodigo(p.getCodigo()) != null) throw new RuntimeException("Código ya existe.");
        p.setIdProducto(d.nextProductoId++);
        d.productos.add(p);
        Store.save();
    }

    public void actualizar(Producto p) {
        Store.Data d = Store.data();
        Producto current = d.productos.stream().filter(x -> x.getIdProducto() == p.getIdProducto()).findFirst().orElse(null);
        if (current == null) throw new RuntimeException("Producto no encontrado.");
        for (Producto other : d.productos) {
            if (other.getIdProducto() != p.getIdProducto() && other.getCodigo().equalsIgnoreCase(p.getCodigo()))
                throw new RuntimeException("Código ya existe.");
        }
        current.setCodigo(p.getCodigo());
        current.setNombre(p.getNombre());
        current.setPrecio(p.getPrecio());
        current.setStock(p.getStock());
        current.setActivo(p.isActivo());
        Store.save();
    }
}
