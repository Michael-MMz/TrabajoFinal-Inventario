package dao;

import model.Cliente;
import model.Usuario;
import model.Venta;
import storage.Store;

import java.util.*;
import java.util.stream.Collectors;

public class ReporteDAO {

    public static class VentaReporteRow {
        public int idVenta;
        public String fecha;
        public double total;
        public String cliente;
        public String usuario;
    }

    public List<VentaReporteRow> ventasPorRango(String desde, String hasta) {
        String d = (desde == null) ? "0000-01-01 00:00:00" : desde.trim();
        String h = (hasta == null) ? "9999-12-31 23:59:59" : hasta.trim();

        return Store.data().ventas.stream()
                .filter(v -> v.getFecha().compareTo(d) >= 0 && v.getFecha().compareTo(h) <= 0)
                .sorted(Comparator.comparing(Venta::getIdVenta))
                .map(v -> {
                    VentaReporteRow r = new VentaReporteRow();
                    r.idVenta = v.getIdVenta();
                    r.fecha = v.getFecha();
                    r.total = v.getTotal();

                    r.cliente = "-";
                    if (v.getIdCliente() != null) {
                        Cliente c = Store.data().clientes.stream().filter(x -> x.getIdCliente() == v.getIdCliente()).findFirst().orElse(null);
                        if (c != null) r.cliente = c.getApellidos() + ", " + c.getNombres();
                    }
                    Usuario u = Store.data().usuarios.stream().filter(x -> x.getIdUsuario() == v.getIdUsuario()).findFirst().orElse(null);
                    r.usuario = (u == null) ? "-" : u.getUsuario();
                    return r;
                })
                .collect(Collectors.toList());
    }
}
