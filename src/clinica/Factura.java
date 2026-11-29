package clinica;

public class Factura extends Comprobante {

    private String ruc;
    private String razonSocial;

    public Factura(String numero, AtencionVeterinaria atencion, Cliente cliente, String ruc, String razonSocial) {
        super(numero, atencion, cliente);
        this.ruc = ruc;
        this.razonSocial = razonSocial;
    }

    public String getRuc() {
        return ruc;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    @Override
    public String getTipo() {
        return "Factura";
    }

    @Override
    protected String datosAdicionales() {
        return "RUC: " + ruc + "\nRazón social: " + razonSocial + "\n";
    }
}
