package logica;

import java.util.ArrayList;
import java.util.List;
import modelo.Rol;
import modelo.Usuario;

public class ServicioAutenticacion {
    private final List<Usuario> usuarios;
    private Usuario usuarioActivo;

    public ServicioAutenticacion() {
        this.usuarios = new ArrayList<>();
        cargarUsuariosIniciales();
    }

    private void cargarUsuariosIniciales() {
        usuarios.add(new Usuario("admin", "admin123", "Carlos Mendoza", Rol.ADMINISTRADOR));
        usuarios.add(new Usuario("jperez", "1234", "Juan Pérez", Rol.USUARIO));
        usuarios.add(new Usuario("mgarcia", "abcd", "María García", Rol.USUARIO));
    }

    public ResultadoLogin autenticar(String username, String password) {
        if (username == null || username.trim().isEmpty() || password == null || password.trim().isEmpty()) {
            return new ResultadoLogin(false, "Complete todos los campos antes de ingresar.", null);
        }

        Usuario encontrado = buscarPorUsername(username.trim());

        if (encontrado == null) {
            return new ResultadoLogin(false, "El usuario ingresado no existe.", null);
        }

        // Si ya está bloqueado, impide el acceso incluso con credenciales correctas
        if (encontrado.isBloqueado()) {
            return new ResultadoLogin(false, "Cuenta BLOQUEADA. Contacte al administrador.", null);
        }

        if (encontrado.getPassword().equals(password)) {
            encontrado.reiniciarIntentos();
            this.usuarioActivo = encontrado;
            return new ResultadoLogin(true, "Acceso concedido.", encontrado);
        } else {
            encontrado.registrarIntentoFallido();
            if (encontrado.isBloqueado()) {
                return new ResultadoLogin(false, "Clave incorrecta. Cuenta BLOQUEADA (0 intentos restantes).", null);
            }
            return new ResultadoLogin(
                false,
                "Clave incorrecta. Intentos restantes: " + encontrado.getIntentosRestantes(),
                null
            );
        }
    }

    public Usuario buscarPorUsername(String username) {
        for (Usuario u : usuarios) {
            if (u.getUsername().equalsIgnoreCase(username)) {
                return u;
            }
        }
        return null;
    }

    public boolean desbloquearUsuario(String username) {
        Usuario u = buscarPorUsername(username);
        if (u != null && u.isBloqueado()) {
            u.desbloquear();
            return true;
        }
        return false;
    }

    public List<Usuario> obtenerTodosLosUsuarios() {
        return usuarios;
    }

    public Usuario getUsuarioActivo() {
        return usuarioActivo;
    }

    public void cerrarSesion() {
        this.usuarioActivo = null;
    }
}