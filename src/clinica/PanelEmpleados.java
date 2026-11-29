package clinica;

import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class PanelEmpleados extends PanelCrud {

    private String dniSesion;

    public PanelEmpleados(Clinica clinica, String dniSesion) {
        super(clinica, "Gestión de personal",
                new String[]{"DNI", "Nombres", "Apellidos", "Usuario", "Contraseña", "Rol"},
                new JComponent[]{new JTextField(), new JTextField(), new JTextField(), new JTextField(),
                    new JPasswordField(), new JComboBox<>(new String[]{"Administrador", "Recepcionista", "Veterinario"})},
                new String[]{"DNI", "Nombres", "Apellidos", "Usuario", "Rol"});
        this.dniSesion = dniSesion;
        refrescar();
    }

    @Override
    public void refrescar() {
        modelo.setRowCount(0);
        for (Empleado e : clinica.getEmpleados()) {
            modelo.addRow(new Object[]{e.getDni(), e.getNombres(), e.getApellidos(), e.getUsuario(), e.getRol()});
        }
    }

    @Override
    protected void seleccionar(int fila) {
        Empleado e = clinica.buscarEmpleado(modelo.getValueAt(fila, 0).toString());
        if (e != null) {
            poner(0, e.getDni());
            poner(1, e.getNombres());
            poner(2, e.getApellidos());
            poner(3, e.getUsuario());
            poner(4, e.getContrasena());
            poner(5, e.getRol());
        }
    }

    @Override
    protected void agregar() throws Exception {
        String rol = texto(5);
        Empleado e;
        if (rol.equals("Administrador")) {
            e = new Administrador(texto(0).trim(), texto(1).trim(), texto(2).trim(), texto(3).trim(), texto(4));
        } else if (rol.equals("Recepcionista")) {
            e = new Recepcionista(texto(0).trim(), texto(1).trim(), texto(2).trim(), texto(3).trim(), texto(4));
        } else {
            e = new Veterinario(texto(0).trim(), texto(1).trim(), texto(2).trim(), texto(3).trim(), texto(4));
        }
        clinica.agregarEmpleado(e);
    }

    @Override
    protected void modificar() throws Exception {
        clinica.modificarEmpleado(texto(0).trim(), texto(1), texto(2), texto(3), texto(4));
    }

    @Override
    protected void eliminar() throws Exception {
        clinica.eliminarEmpleado(texto(0).trim(), dniSesion);
    }
}
