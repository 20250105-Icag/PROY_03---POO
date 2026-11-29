package clinica;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.time.LocalDate;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class PanelCitas extends PanelModulo {

    private Clinica clinica;
    private JComboBox<String> cbMascota = new JComboBox<>();
    private JComboBox<String> cbVeterinario = new JComboBox<>();
    private JComboBox<String> cbServicio = new JComboBox<>();
    private JTextField txtFecha = new JTextField(LocalDate.now().toString());
    private JTextField txtHora = new JTextField("09:00");
    private DefaultTableModel modelo;
    private JTable tabla;

    public PanelCitas(Clinica clinica) {
        this.clinica = clinica;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel titulo = new JLabel("Programación de citas (horario de atención 08:00 a 18:00)");
        titulo.setFont(titulo.getFont().deriveFont(java.awt.Font.BOLD, 16f));
        JPanel formulario = new JPanel(new GridLayout(5, 2, 5, 5));
        formulario.add(new JLabel("Mascota"));
        formulario.add(cbMascota);
        formulario.add(new JLabel("Veterinario"));
        formulario.add(cbVeterinario);
        formulario.add(new JLabel("Servicio solicitado"));
        formulario.add(cbServicio);
        formulario.add(new JLabel("Fecha (AAAA-MM-DD)"));
        formulario.add(txtFecha);
        formulario.add(new JLabel("Hora (HH:MM)"));
        formulario.add(txtHora);
        JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnProgramar = new JButton("Programar cita");
        JButton btnCancelar = new JButton("Cancelar cita seleccionada");
        botones.add(btnProgramar);
        botones.add(btnCancelar);

        JPanel norte = new JPanel(new BorderLayout(5, 5));
        norte.add(titulo, BorderLayout.NORTH);
        norte.add(formulario, BorderLayout.CENTER);
        norte.add(botones, BorderLayout.SOUTH);
        add(norte, BorderLayout.NORTH);

        modelo = new DefaultTableModel(new String[]{"N°", "Mascota", "Veterinario", "Fecha", "Hora", "Servicio", "Estado"}, 0) {
            @Override
            public boolean isCellEditable(int f, int c) {
                return false;
            }
        };
        tabla = new JTable(modelo);
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        btnProgramar.addActionListener(e -> programar());
        btnCancelar.addActionListener(e -> cancelar());
        refrescar();
    }

    private String codigo(JComboBox<String> cb) {
        Object o = cb.getSelectedItem();
        return o == null ? null : o.toString().split(" - ")[0];
    }

    private void programar() {
        try {
            Cita c = clinica.crearCita(codigo(cbMascota), codigo(cbVeterinario), codigo(cbServicio), txtFecha.getText(), txtHora.getText());
            JOptionPane.showMessageDialog(this, "Cita N° " + c.getNumero() + " registrada con estado Programada", "Confirmación", JOptionPane.INFORMATION_MESSAGE);
            refrescar();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Cita rechazada", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void cancelar() {
        try {
            int fila = tabla.getSelectedRow();
            if (fila < 0) {
                throw new Exception("Seleccione una cita de la tabla");
            }
            clinica.cancelarCita(Integer.parseInt(modelo.getValueAt(fila, 0).toString()));
            JOptionPane.showMessageDialog(this, "Cita cancelada", "Confirmación", JOptionPane.INFORMATION_MESSAGE);
            refrescar();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    @Override
    public void refrescar() {
        cbMascota.removeAllItems();
        for (Mascota m : clinica.getMascotas()) {
            cbMascota.addItem(m.getCodigo() + " - " + m.getNombre() + " (" + m.getEspecie() + ")");
        }
        cbVeterinario.removeAllItems();
        for (Empleado e : clinica.getEmpleados()) {
            if (e instanceof Veterinario) {
                cbVeterinario.addItem(e.getDni() + " - " + e.getNombreCompleto());
            }
        }
        cbServicio.removeAllItems();
        for (Servicio s : clinica.getServicios()) {
            cbServicio.addItem(s.getCodigo() + " - " + s.getNombre() + " (" + s.getDuracionMinutos() + " min)");
        }
        modelo.setRowCount(0);
        for (Cita c : clinica.getCitas()) {
            modelo.addRow(new Object[]{c.getNumero(), c.getMascota().getNombre(), c.getVeterinario().getNombreCompleto(),
                c.getFecha().toString(), c.getHora().toString() + " - " + c.getHoraFin(), c.getServicio().getNombre(), c.getEstado()});
        }
    }
}
