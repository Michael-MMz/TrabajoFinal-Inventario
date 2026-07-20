package test;

import model.Producto;
import org.junit.Test;
import static org.junit.Assert.*;

public class ProductoStockTest {

    @Test
    public void testStockYEstadoProducto() {

        Producto producto = new Producto();

        producto.setCodigo("P002");
        producto.setNombre("Leche");
        producto.setPrecio(4.50);
        producto.setStock(20);
        producto.setActivo(true);

        assertEquals(20, producto.getStock());
        assertTrue(producto.isActivo());

        producto.setStock(15);

        assertEquals(15, producto.getStock());
    }
}