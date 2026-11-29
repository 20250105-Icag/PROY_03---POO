package clinica;

import java.time.LocalDate;

public class Medicamento {

    private String codigo;
    private String nombre;
    private int stock;
    private double precioUnitario;
    private LocalDate vencimiento;

    public Medicamento(String codigo, String nombre, int stock, double precioUnitario, LocalDate vencimiento) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.stock = stock;
        this.precioUnitario = precioUnitario;
        this.vencimiento = vencimiento;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public LocalDate getVencimiento() {
        return vencimiento;
    }

    public void setVencimiento(LocalDate vencimiento) {
        this.vencimiento = vencimiento;
    }

    public boolean estaVencido() {
        return vencimiento.isBefore(LocalDate.now());
    }
}
