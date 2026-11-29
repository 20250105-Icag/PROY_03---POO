package clinica;

import javax.swing.JComponent;
import javax.swing.JTextField;

public class PanelMedicamentos extends PanelCrud {

    public PanelMedicamentos(Clinica clinica) {
        super(clinica, "Medicamentos e inventario",
                new String[]{"Código", "Nombre", "Stock", "Precio unitario (S/)", "Vencimiento (AAAA-MM-DD)"},
                new JComponent[]{new JTextField(), new JTextField(), new JTextField(), new JTextField(), new JTextField()},
                new String[]{"Código", "Nombre", "Stock", "Precio unitario", "Vencimiento", "Situación"});
        refrescar();
    }

    @Override
    public void refrescar() {
        modelo.setRowCount(0);
        for (Medicamento m : clinica.getMedicamentos()) {
            modelo.addRow(new Object[]{m.getCodigo(), m.getNombre(), m.getStock(), m.getPrecioUnitario(),
                m.getVencimiento().toString(), m.estaVencido() ? "VENCIDO" : "Vigente"});
        }
    }

    @Override
    protected void agregar() throws Exception {
        clinica.agregarMedicamento(texto(0), texto(1), texto(2), texto(3), texto(4));
    }

    @Override
    protected void modificar() throws Exception {
        clinica.modificarMedicamento(texto(0).trim(), texto(1), texto(2), texto(3), texto(4));
    }

    @Override
    protected void eliminar() throws Exception {
        clinica.eliminarMedicamento(texto(0).trim());
    }
}
