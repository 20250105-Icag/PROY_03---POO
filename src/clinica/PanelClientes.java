package clinica;

import javax.swing.JComponent;
import javax.swing.JTextField;

public class PanelClientes extends PanelCrud {

    public PanelClientes(Clinica clinica) {
        super(clinica, "Gestión de clientes",
                new String[]{"DNI", "Nombres", "Apellidos", "Teléfono", "Correo electrónico", "Dirección"},
                new JComponent[]{new JTextField(), new JTextField(), new JTextField(), new JTextField(), new JTextField(), new JTextField()},
                new String[]{"DNI", "Nombres", "Apellidos", "Teléfono", "Correo", "Dirección", "Categoría", "Atenciones"});
        refrescar();
    }

    @Override
    public void refrescar() {
        modelo.setRowCount(0);
        for (Cliente c : clinica.getClientes()) {
            modelo.addRow(new Object[]{c.getDni(), c.getNombres(), c.getApellidos(), c.getTelefono(), c.getCorreo(),
                c.getDireccion(), c.getCategoria(), c.getAtencionesFinalizadas()});
        }
    }

    @Override
    protected void agregar() throws Exception {
        clinica.agregarCliente(new Cliente(texto(0).trim(), texto(1).trim(), texto(2).trim(), texto(3).trim(), texto(4).trim(), texto(5).trim()));
    }

    @Override
    protected void modificar() throws Exception {
        clinica.modificarCliente(texto(0).trim(), texto(1), texto(2), texto(3), texto(4), texto(5));
    }

    @Override
    protected void eliminar() throws Exception {
        clinica.eliminarCliente(texto(0).trim());
    }
}
