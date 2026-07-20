package controller;

import dao.ProductoDAO;
import model.Producto;
import java.util.List;

public class ProductoController {

    private ProductoDAO productoDAO;

    public ProductoController() {
        productoDAO = new ProductoDAO();
    }

    public List<Producto> listarProductos(String filtro) {
        return productoDAO.listar(filtro);
    }

    public Producto buscarPorCodigo(String codigo) {
        return productoDAO.buscarPorCodigo(codigo);
    }

    public void insertarProducto(Producto producto) {
        productoDAO.insertar(producto);
    }

    public void actualizarProducto(Producto producto) {
        productoDAO.actualizar(producto);
    }
}