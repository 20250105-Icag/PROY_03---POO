package clinica;

import java.time.LocalDate;

public class Perro extends Mascota {

    public Perro(String codigo, String dniCliente, String nombre, String raza, String sexo,
            LocalDate fechaNacimiento, double peso, String estado) {
        super(codigo, dniCliente, nombre, raza, sexo, fechaNacimiento, peso, estado);
    }

    @Override
    public String getEspecie() {
        return "Perro";
    }

    @Override
    public double dosisSugerida() {
        return getPeso() * 0.50;
    }
}
