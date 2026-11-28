package modelo;

public class Usuario 
{
    public static final int MAX_INTENTOS = 3;

    private String username;
    private String password;
    private String nombreCompleto;
    private Rol rol;
    private int intentosFallidos;
    private boolean bloqueado;

    public Usuario(String username, String password, String nombreCompleto, Rol rol) {
        this.username = username;
        this.password = password;
        this.nombreCompleto = nombreCompleto;
        this.rol = rol;
        this.intentosFallidos = 0;
        this.bloqueado = false;
    }

    public void registrarIntentoFallido() {
        this.intentosFallidos++;
        if (this.intentosFallidos >= MAX_INTENTOS) {
            this.bloqueado = true;
        }
    }

    public void reiniciarIntentos() {
        this.intentosFallidos = 0;
    }

    public void desbloquear() {
        this.bloqueado = false;
        this.intentosFallidos = 0;
    }

    public int getIntentosRestantes() {
        return Math.max(0, MAX_INTENTOS - this.intentosFallidos);
    }

    // Getters
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getNombreCompleto() { return nombreCompleto; }
    public Rol getRol() { return rol; }
    public int getIntentosFallidos() { return intentosFallidos; }
    public boolean isBloqueado() { return bloqueado; }
}