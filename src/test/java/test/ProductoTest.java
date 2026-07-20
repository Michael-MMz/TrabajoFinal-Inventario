package test;

import model.Producto;
import org.junit.Test;
import static org.junit.Assert.*;

public class ProductoTest {

    @Test
    public void testCrearProducto() {

        Producto producto = new Producto();

        producto.setCodigo("P001");
        producto.setNombre("Arroz");
        producto.setPrecio(5.50);
        producto.setStock(10);
        producto.setActivo(true);

        assertEquals("P001", producto.getCodigo());
        assertEquals("Arroz", producto.getNombre());
        assertEquals(5.50, producto.getPrecio(), 0.001);
        assertEquals(10, producto.getStock());
        assertTrue(producto.isActivo());
    }
}