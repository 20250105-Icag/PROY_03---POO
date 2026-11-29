package clinica;

import java.time.LocalDate;

public abstract class Comprobante {

    private String numero;
    private LocalDate fecha;
    private AtencionVeterinaria atencion;
    private Cliente cliente;
    private double subtotal;
    private double descuento;
    private double igv;
    private double total;

    public Comprobante(String numero, AtencionVeterinaria atencion, Cliente cliente) {
        this.numero = numero;
        this.fecha = LocalDate.now();
        this.atencion = atencion;
        this.cliente = cliente;
        double servicio = atencion.getCita().getServicio().getPrecioBase();
        this.subtotal = servicio + atencion.totalMedicamentos();
        this.descuento = servicio * cliente.getDescuento();
        double baseImponible = subtotal - descuento;
        this.igv = baseImponible * Clinica.IGV;
        this.total = baseImponible + igv;
    }

    public String getNumero() {
        return numero;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public AtencionVeterinaria getAtencion() {
        return atencion;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public double getDescuento() {
        return descuento;
    }

    public double getIgv() {
        return igv;
    }

    public double getTotal() {
        return total;
    }

    public abstract String getTipo();

    protected String datosAdicionales() {
        return "";
    }

    public String getTexto() {
        StringBuilder sb = new StringBuilder();
        Servicio s = atencion.getCita().getServicio();
        sb.append("CLÍNICA VETERINARIA PATITAS FELICES\n");
        sb.append(getTipo().toUpperCase()).append(" N° ").append(numero).append("\n");
        sb.append("Fecha: ").append(fecha).append("\n");
        sb.append("Cliente: ").append(cliente.getNombreCompleto()).append(" (DNI ").append(cliente.getDni()).append(")\n");
        sb.append(datosAdicionales());
        sb.append("Mascota: ").append(atencion.getCita().getMascota().getNombre()).append("\n");
        sb.append("----------------------------------------\n");
        sb.append(String.format("%-28s S/ %8.2f%n", s.getNombre(), s.getPrecioBase()));
        for (int i = 0; i < atencion.getNMedicamentos(); i++) {
            Medicamento m = atencion.getMedicamento(i);
            int c = atencion.getCantidad(i);
            sb.append(String.format("%-28s S/ %8.2f%n", m.getNombre() + " x" + c, m.getPrecioUnitario() * c));
        }
        sb.append("----------------------------------------\n");
        sb.append(String.format("%-28s S/ %8.2f%n", "Subtotal", subtotal));
        sb.append(String.format("%-28s S/ %8.2f%n", "Descuento (" + cliente.getCategoria() + ")", -descuento));
        sb.append(String.format("%-28s S/ %8.2f%n", "IGV (18%)", igv));
        sb.append(String.format("%-28s S/ %8.2f%n", "TOTAL", total));
        return sb.toString();
    }
}
