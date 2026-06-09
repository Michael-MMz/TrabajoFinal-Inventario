package model;

import java.io.Serializable;

public class Reclamo implements Serializable {
    private int idReclamo;
    private String fecha;
    private String dni;
    private String descripcion;
    private String estado;
    private String respuesta;

    public int getIdReclamo() { return idReclamo; }
    public void setIdReclamo(int idReclamo) { this.idReclamo = idReclamo; }
    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }
    public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public String getRespuesta() { return respuesta; }
    public void setRespuesta(String respuesta) { this.respuesta = respuesta; }
}
