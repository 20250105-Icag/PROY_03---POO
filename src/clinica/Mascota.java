package clinica;

import java.time.LocalDate;

public abstract class Mascota {

    private String codigo;
    private String dniCliente;
    private String nombre;
    private String raza;
    private String sexo;
    private LocalDate fechaNacimiento;
    private double peso;
    private String estado;

    public Mascota(String codigo, String dniCliente, String nombre, String raza, String sexo,
            LocalDate fechaNacimiento, double peso, String estado) {
        this.codigo = codigo;
        this.dniCliente = dniCliente;
        this.nombre = nombre;
        this.raza = raza;
        this.sexo = sexo;
        this.fechaNacimiento = fechaNacimiento;
        this.peso = peso;
        this.estado = estado;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getDniCliente() {
        return dniCliente;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getRaza() {
        return raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public abstract String getEspecie();

    public abstract double dosisSugerida();
}
