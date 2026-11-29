package clinica;

import java.time.LocalDate;

public class Ave extends Mascota {

    public Ave(String codigo, String dniCliente, String nombre, String raza, String sexo,
            LocalDate fechaNacimiento, double peso, String estado) {
        super(codigo, dniCliente, nombre, raza, sexo, fechaNacimiento, peso, estado);
    }

    @Override
    public String getEspecie() {
        return "Ave";
    }

    @Override
    public double dosisSugerida() {
        return getPeso() * 0.10 + 0.05;
    }
}
