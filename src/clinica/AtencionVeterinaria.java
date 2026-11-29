package clinica;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class AtencionVeterinaria {

    private Cita cita;
    private String diagnostico = "";
    private String observaciones = "";
    private String tratamiento = "";
    private Medicamento[] medicamentos = new Medicamento[20];
    private int[] cantidades = new int[20];
    private int nMedicamentos;
    private String estado;
    private String[] historial = new String[10];
    private int nHistorial;

    public AtencionVeterinaria(Cita cita) {
        this.cita = cita;
        cambiarEstado("En Atención");
    }

    public Cita getCita() {
        return cita;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public String getTratamiento() {
        return tratamiento;
    }

    public void setTratamiento(String tratamiento) {
        this.tratamiento = tratamiento;
    }

    public String getEstado() {
        return estado;
    }

    public void cambiarEstado(String nuevo) {
        estado = nuevo;
        cita.setEstado(nuevo);
        String fila = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")) + "  ->  " + nuevo;
        if (nHistorial < historial.length) {
            historial[nHistorial++] = fila;
        }
    }

    public String[] getHistorial() {
        String[] copia = new String[nHistorial];
        for (int i = 0; i < nHistorial; i++) {
            copia[i] = historial[i];
        }
        return copia;
    }

    public int getNMedicamentos() {
        return nMedicamentos;
    }

    public Medicamento getMedicamento(int i) {
        return medicamentos[i];
    }

    public int getCantidad(int i) {
        return cantidades[i];
    }

    public int cantidadDe(Medicamento m) {
        for (int i = 0; i < nMedicamentos; i++) {
            if (medicamentos[i] == m) {
                return cantidades[i];
            }
        }
        return 0;
    }

    public void agregarMedicamento(Medicamento m, int cantidad) throws Exception {
        for (int i = 0; i < nMedicamentos; i++) {
            if (medicamentos[i] == m) {
                cantidades[i] += cantidad;
                return;
            }
        }
        if (nMedicamentos == medicamentos.length) {
            throw new Exception("Se alcanzó el máximo de medicamentos por atención");
        }
        medicamentos[nMedicamentos] = m;
        cantidades[nMedicamentos] = cantidad;
        nMedicamentos++;
    }

    public double totalMedicamentos() {
        double total = 0;
        for (int i = 0; i < nMedicamentos; i++) {
            total += medicamentos[i].getPrecioUnitario() * cantidades[i];
        }
        return total;
    }
}
