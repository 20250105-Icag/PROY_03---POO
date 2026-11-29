package clinica;

public class ClienteFrecuente extends Cliente {

    public ClienteFrecuente(Cliente c) {
        super(c.getDni(), c.getNombres(), c.getApellidos(), c.getTelefono(), c.getCorreo(), c.getDireccion());
        setAtencionesFinalizadas(c.getAtencionesFinalizadas());
    }

    @Override
    public double getDescuento() {
        return 0.10;
    }

    @Override
    public String getCategoria() {
        return "Cliente Frecuente";
    }
}
