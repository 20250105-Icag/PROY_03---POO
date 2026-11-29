package clinica;

import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JTextField;

public class PanelMascotas extends PanelCrud {

    public PanelMascotas(Clinica clinica) {
        super(clinica, "Gestión de mascotas",
                new String[]{"Código", "DNI del cliente", "Nombre", "Especie", "Raza", "Sexo", "Fecha de nacimiento (AAAA-MM-DD)", "Peso (kg)", "Estado"},
                new JComponent[]{new JTextField(), new JTextField(), new JTextField(),
                    new JComboBox<>(new String[]{"Perro", "Gato", "Ave"}), new JTextField(),
                    new JComboBox<>(new String[]{"Macho", "Hembra"}), new JTextField(), new JTextField(),
                    new JComboBox<>(new String[]{"Activa", "Hospitalizada", "Inactiva"})},
                new String[]{"Código", "DNI cliente", "Nombre", "Especie", "Raza", "Sexo", "Nacimiento", "Peso", "Estado", "Dosis sugerida (ml)"});
        refrescar();
    }

    @Override
    public void refrescar() {
        modelo.setRowCount(0);
        for (Mascota m : clinica.getMascotas()) {
            modelo.addRow(new Object[]{m.getCodigo(), m.getDniCliente(), m.getNombre(), m.getEspecie(), m.getRaza(),
                m.getSexo(), m.getFechaNacimiento().toString(), m.getPeso(), m.getEstado(), String.format("%.2f", m.dosisSugerida())});
        }
    }

    @Override
    protected void agregar() throws Exception {
        clinica.crearMascota(texto(3), texto(0), texto(1), texto(2), texto(4), texto(5), texto(6), texto(7), texto(8));
    }

    @Override
    protected void modificar() throws Exception {
        clinica.modificarMascota(texto(0).trim(), texto(2), texto(4), texto(5), texto(6), texto(7), texto(8));
    }

    @Override
    protected void eliminar() throws Exception {
        clinica.eliminarMascota(texto(0).trim());
    }
}
