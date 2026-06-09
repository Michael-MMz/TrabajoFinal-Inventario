package model;

import java.io.Serializable;
import java.util.*;

public class Venta implements Serializable {
    private int idVenta;
    private String fecha;
    private Integer idCliente;
    private int idUsuario;
    private double total;
    private List<VentaItem> items = new ArrayList<>();

    public int getIdVenta() { return idVenta; }
    public void setIdVenta(int idVenta) { this.idVenta = idVenta; }
    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }
    public Integer getIdCliente() { return idCliente; }
    public void setIdCliente(Integer idCliente) { this.idCliente = idCliente; }
    public int getIdUsuario() { return idUsuario; }
    public void setIdUsuario(int idUsuario) { this.idUsuario = idUsuario; }
    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }
    public List<VentaItem> getItems() { return items; }
    public void setItems(List<VentaItem> items) { this.items = items; }
}
