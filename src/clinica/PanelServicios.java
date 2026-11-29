package clinica;

import javax.swing.JComponent;
import javax.swing.JTextField;

public class PanelServicios extends PanelCrud {

    public PanelServicios(Clinica clinica) {
        super(clinica, "Gestión de servicios veterinarios",
                new String[]{"Código", "Nombre", "Precio base (S/)", "Duración estimada (minutos)"},
                new JComponent[]{new JTextField(), new JTextField(), new JTextField(), new JTextField()},
                new String[]{"Código", "Nombre", "Precio base", "Duración (min)"});
        refrescar();
    }

    @Override
    public void refrescar() {
        modelo.setRowCount(0);
        for (Servicio s : clinica.getServicios()) {
            modelo.addRow(new Object[]{s.getCodigo(), s.getNombre(), s.getPrecioBase(), s.getDuracionMinutos()});
        }
    }

    @Override
    protected void agregar() throws Exception {
        clinica.agregarServicio(texto(0), texto(1), texto(2), texto(3));
    }

    @Override
    protected void modificar() throws Exception {
        clinica.modificarServicio(texto(0).trim(), texto(1), texto(2), texto(3));
    }

    @Override
    protected void eliminar() throws Exception {
        clinica.eliminarServicio(texto(0).trim());
    }
}
