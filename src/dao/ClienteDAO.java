package dao;

import model.Cliente;
import storage.Store;

import java.util.*;
import java.util.stream.Collectors;

public class ClienteDAO {

    public List<Cliente> listar(String filtro) {
        Store.init();
        String f = (filtro == null) ? "" : filtro.trim().toLowerCase();
        return Store.data().clientes.stream()
                .filter(c -> f.isEmpty()
                        || (c.getDni()!=null && c.getDni().toLowerCase().contains(f))
                        || (c.getNombres()!=null && c.getNombres().toLowerCase().contains(f))
                        || (c.getApellidos()!=null && c.getApellidos().toLowerCase().contains(f)))
                .sorted(Comparator.comparing(Cliente::getIdCliente))
                .collect(Collectors.toList());
    }

    public Cliente buscarPorDni(String dni) {
        Store.init();
        for (Cliente c : Store.data().clientes) {
            if (c.getDni()!=null && c.getDni().equalsIgnoreCase(dni)) return c;
        }
        return null;
    }

    public void insertar(Cliente c) {
        Store.Data d = Store.data();
        if (buscarPorDni(c.getDni()) != null) throw new RuntimeException("DNI ya existe.");
        c.setIdCliente(d.nextClienteId++);
        d.clientes.add(c);
        Store.save();
    }

    public void actualizar(Cliente c) {
        Store.Data d = Store.data();
        Cliente current = d.clientes.stream().filter(x -> x.getIdCliente() == c.getIdCliente()).findFirst().orElse(null);
        if (current == null) throw new RuntimeException("Cliente no encontrado.");
        for (Cliente other : d.clientes) {
            if (other.getIdCliente() != c.getIdCliente() && other.getDni()!=null && other.getDni().equalsIgnoreCase(c.getDni()))
                throw new RuntimeException("DNI ya existe.");
        }
        current.setDni(c.getDni());
        current.setNombres(c.getNombres());
        current.setApellidos(c.getApellidos());
        current.setTelefono(c.getTelefono());
        current.setDireccion(c.getDireccion());
        current.setActivo(c.isActivo());
        Store.save();
    }
}
