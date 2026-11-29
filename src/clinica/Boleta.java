package clinica;

public class Boleta extends Comprobante {

    public Boleta(String numero, AtencionVeterinaria atencion, Cliente cliente) {
        super(numero, atencion, cliente);
    }

    @Override
    public String getTipo() {
        return "Boleta";
    }
}
