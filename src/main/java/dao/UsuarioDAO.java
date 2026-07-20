package dao;

import model.Usuario;
import storage.Store;

public class UsuarioDAO {

    public void ensureAdmin() {
        Store.init();
        Store.Data d = Store.data();

        // Crear usuario ADMIN si no existe
        boolean existeAdmin = d.usuarios.stream()
                .anyMatch(u -> "admin".equalsIgnoreCase(u.getUsuario()));

        if (!existeAdmin) {
            Usuario admin = new Usuario();
            admin.setIdUsuario(d.nextUsuarioId++);
            admin.setUsuario("admin");
            admin.setPassword("Admin123");
            admin.setRol("ADMIN");
            d.usuarios.add(admin);
        }

        // Crear usuario CAJERO si no existe
        boolean existeCajero = d.usuarios.stream()
                .anyMatch(u -> "cajero".equalsIgnoreCase(u.getUsuario()));

        if (!existeCajero) {
            Usuario cajero = new Usuario();
            cajero.setIdUsuario(d.nextUsuarioId++);
            cajero.setUsuario("cajero");
            cajero.setPassword("Cajero123");
            cajero.setRol("CAJERO");
            d.usuarios.add(cajero);
        }

        // Crear usuario REPOSICION si no existe
        boolean existeReposicion = d.usuarios.stream()
                .anyMatch(u -> "reposicion".equalsIgnoreCase(u.getUsuario()));

        if (!existeReposicion) {
            Usuario reposicion = new Usuario();
            reposicion.setIdUsuario(d.nextUsuarioId++);
            reposicion.setUsuario("reposicion");
            reposicion.setPassword("Repo123");
            reposicion.setRol("REPOSICION");
            d.usuarios.add(reposicion);
        }

        Store.save();
    }

    public static class LoginResult {
        public boolean ok;
        public String mensaje;
        public int idUsuario;
        public String usuario;
        public String rol;
    }

    public LoginResult login(String user, String pass) {
        Store.init();

        LoginResult r = new LoginResult();

        for (Usuario u : Store.data().usuarios) {
            if (u.getUsuario().equalsIgnoreCase(user)
                    && u.getPassword().equals(pass)) {

                r.ok = true;
                r.idUsuario = u.getIdUsuario();
                r.usuario = u.getUsuario();
                r.rol = u.getRol();

                return r;
            }
        }

        r.ok = false;
        r.mensaje = "Usuario o contraseña incorrectos.";

        return r;
    }
}