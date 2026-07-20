package test;

import model.VentaItem;
import org.junit.Test;
import static org.junit.Assert.*;

public class VentaItemTest {

    @Test
    public void testCalcularSubtotal() {

        VentaItem item = new VentaItem(
                "P001",
                "Arroz",
                5.50,
                3
        );

        double subtotal = item.getSubtotal();

        assertEquals(16.50, subtotal, 0.001);
    }
}