package controller;

import dao.VentaDAO;
import model.VentaItem;
import java.util.List;

public class VentaController {

    private VentaDAO ventaDAO;

    public VentaController() {
        ventaDAO = new VentaDAO();
    }

    public int registrarVenta(
            int idUsuario,
            Integer idCliente,
            List<VentaItem> items) {

        return ventaDAO.registrarVenta(
                idUsuario,
                idCliente,
                items);
    }
}