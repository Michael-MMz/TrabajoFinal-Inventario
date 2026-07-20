package dao;

import model.Reclamo;
import storage.Store;
import util.TimeUtil;

import java.util.*;
import java.util.stream.Collectors;

public class ReclamoDAO {

    public static class ReclamoRow {
        public int id;
        public String fecha;
        public String dni;
        public String descripcion;
        public String estado;
        public String respuesta;
    }

    public void registrar(String dni, String descripcion) {
        Store.Data d = Store.data();
        Reclamo r = new Reclamo();
        r.setIdReclamo(d.nextReclamoId++);
        r.setFecha(TimeUtil.now());
        r.setDni((dni == null || dni.isBlank()) ? null : dni.trim());
        r.setDescripcion(descripcion);
        r.setEstado("REGISTRADO");
        r.setRespuesta(null);
        d.reclamos.add(r);
        Store.save();
    }

    public void actualizarEstado(int id, String estado, String respuesta) {
        Reclamo r = Store.data().reclamos.stream().filter(x -> x.getIdReclamo() == id).findFirst().orElse(null);
        if (r == null) throw new RuntimeException("Reclamo no encontrado");
        r.setEstado(estado);
        r.setRespuesta(respuesta);
        Store.save();
    }

    public List<ReclamoRow> listar(String filtro) {
        String f = (filtro == null) ? "" : filtro.trim().toLowerCase();
        return Store.data().reclamos.stream()
                .filter(r -> f.isEmpty()
                        || String.valueOf(r.getIdReclamo()).contains(f)
                        || (r.getDni()!=null && r.getDni().toLowerCase().contains(f))
                        || (r.getDescripcion()!=null && r.getDescripcion().toLowerCase().contains(f))
                        || (r.getEstado()!=null && r.getEstado().toLowerCase().contains(f)))
                .sorted(Comparator.comparing(Reclamo::getIdReclamo))
                .map(r -> {
                    ReclamoRow row = new ReclamoRow();
                    row.id = r.getIdReclamo();
                    row.fecha = r.getFecha();
                    row.dni = r.getDni();
                    row.descripcion = r.getDescripcion();
                    row.estado = r.getEstado();
                    row.respuesta = r.getRespuesta();
                    return row;
                })
                .collect(Collectors.toList());
    }
}
