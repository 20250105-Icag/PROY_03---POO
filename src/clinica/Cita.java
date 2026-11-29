package clinica;

import java.time.LocalDate;
import java.time.LocalTime;

public class Cita {

    private int numero;
    private Mascota mascota;
    private Veterinario veterinario;
    private LocalDate fecha;
    private LocalTime hora;
    private Servicio servicio;
    private String estado;

    public Cita(int numero, Mascota mascota, Veterinario veterinario, LocalDate fecha, LocalTime hora, Servicio servicio) {
        this.numero = numero;
        this.mascota = mascota;
        this.veterinario = veterinario;
        this.fecha = fecha;
        this.hora = hora;
        this.servicio = servicio;
        this.estado = "Programada";
    }

    public int getNumero() {
        return numero;
    }

    public Mascota getMascota() {
        return mascota;
    }

    public Veterinario getVeterinario() {
        return veterinario;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public LocalTime getHora() {
        return hora;
    }

    public LocalTime getHoraFin() {
        return hora.plusMinutes(servicio.getDuracionMinutos());
    }

    public Servicio getServicio() {
        return servicio;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public boolean estaActiva() {
        return estado.equals("Programada") || estado.equals("En Atención");
    }
}
