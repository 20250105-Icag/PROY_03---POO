package clinica;

public abstract class Empleado extends Persona {

    private String usuario;
    private String contrasena;

    public Empleado(String dni, String nombres, String apellidos, String usuario, String contrasena) {
        super(dni, nombres, apellidos);
        this.usuario = usuario;
        this.contrasena = contrasena;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public abstract String getRol();

    public abstract String[] getModulos();
}
