package logica;

import modelo.Usuario;

public class ResultadoLogin {
    private boolean exito;
    private String mensaje;
    private Usuario usuario;

    public ResultadoLogin(boolean exito, String mensaje, Usuario usuario) {
        this.exito = exito;
        this.mensaje = mensaje;
        this.usuario = usuario;
    }

    public boolean isExito() { return exito; }
    public String getMensaje() { return mensaje; }
    public Usuario getUsuario() { return usuario; }
}