package clinica;

public class Cliente extends Persona {

    private String telefono;
    private String correo;
    private String direccion;
    private int atencionesFinalizadas;

    public Cliente(String dni, String nombres, String apellidos, String telefono, String correo, String direccion) {
        super(dni, nombres, apellidos);
        this.telefono = telefono;
        this.correo = correo;
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public int getAtencionesFinalizadas() {
        return atencionesFinalizadas;
    }

    public void setAtencionesFinalizadas(int atencionesFinalizadas) {
        this.atencionesFinalizadas = atencionesFinalizadas;
    }

    public void sumarAtencion() {
        atencionesFinalizadas++;
    }

    public double getDescuento() {
        return 0;
    }

    public String getCategoria() {
        return "Regular";
    }
}
