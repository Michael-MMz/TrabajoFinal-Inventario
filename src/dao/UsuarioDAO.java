package dao;

import model.Usuario;
import storage.Store;

public class UsuarioDAO {

    public void ensureAdmin() {
        Store.init();
        Store.Data d = Store.data();
        boolean exists = d.usuarios.stream().anyMatch(u -> "admin".equalsIgnoreCase(u.getUsuario()));
        if (!exists) {
            Usuario u = new Usuario();
            u.setIdUsuario(d.nextUsuarioId++);
            u.setUsuario("admin");
            u.setPassword("Admin123");
            u.setRol("ADMIN");
            d.usuarios.add(u);
            Store.save();
        }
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
            if (u.getUsuario().equalsIgnoreCase(user) && u.getPassword().equals(pass)) {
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
