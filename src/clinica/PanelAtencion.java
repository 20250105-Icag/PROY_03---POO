package clinica;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class PanelAtencion extends PanelModulo {

    private Clinica clinica;
    private Veterinario veterinario;
    private DefaultTableModel modelo;
    private JTable tabla;
    private JLabel lblMascota = new JLabel("Seleccione una cita");
    private JLabel lblDosis = new JLabel(" ");
    private JTextArea txtDiagnostico = new JTextArea(2, 30);
    private JTextArea txtObservaciones = new JTextArea(2, 30);
    private JTextArea txtTratamiento = new JTextArea(2, 30);
    private JComboBox<String> cbMedicamento = new JComboBox<>();
    private JTextField txtCantidad = new JTextField("1", 4);
    private JTextArea txtResumen = new JTextArea(5, 30);
    private int citaActual = -1;

    public PanelAtencion(Clinica clinica, Veterinario veterinario) {
        this.clinica = clinica;
        this.veterinario = veterinario;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        modelo = new DefaultTableModel(new String[]{"N°", "Fecha", "Hora", "Mascota", "Servicio", "Estado"}, 0) {
            @Override
            public boolean isCellEditable(int f, int c) {
                return false;
            }
        };
        tabla = new JTable(modelo);
        tabla.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tabla.getSelectedRow() >= 0) {
                seleccionar();
            }
        });
        JButton btnIniciar = new JButton("Iniciar atención");
        JPanel norte = new JPanel(new BorderLayout(5, 5));
        JLabel titulo = new JLabel("Atención veterinaria - " + veterinario.getNombreCompleto());
        titulo.setFont(titulo.getFont().deriveFont(java.awt.Font.BOLD, 16f));
        norte.add(titulo, BorderLayout.NORTH);
        JScrollPane sp = new JScrollPane(tabla);
        sp.setPreferredSize(new java.awt.Dimension(600, 130));
        norte.add(sp, BorderLayout.CENTER);
        JPanel pBtn = new JPanel(new FlowLayout(FlowLayout.LEFT));
        pBtn.add(btnIniciar);
        norte.add(pBtn, BorderLayout.SOUTH);
        add(norte, BorderLayout.NORTH);

        JPanel formulario = new JPanel(new GridLayout(0, 2, 5, 5));
        formulario.add(new JLabel("Mascota"));
        formulario.add(lblMascota);
        formulario.add(new JLabel("Dosis sugerida"));
        formulario.add(lblDosis);
        formulario.add(new JLabel("Diagnóstico"));
        formulario.add(new JScrollPane(txtDiagnostico));
        formulario.add(new JLabel("Observaciones"));
        formulario.add(new JScrollPane(txtObservaciones));
        formulario.add(new JLabel("Tratamiento"));
        formulario.add(new JScrollPane(txtTratamiento));
        JPanel pMed = new JPanel(new FlowLayout(FlowLayout.LEFT));
        pMed.add(cbMedicamento);
        pMed.add(new JLabel("Cantidad"));
        pMed.add(txtCantidad);
        JButton btnMed = new JButton("Agregar medicamento");
        formulario.add(btnMed);
        formulario.add(pMed);
        txtResumen.setEditable(false);
        formulario.add(new JLabel("Detalle y historial de estados"));
        formulario.add(new JScrollPane(txtResumen));

        JPanel centro = new JPanel(new BorderLayout(5, 5));
        centro.add(formulario, BorderLayout.CENTER);
        JPanel pAcciones = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnGuardar = new JButton("Guardar diagnóstico y tratamiento");
        JButton btnFinalizar = new JButton("Finalizar atención");
        JButton btnCancelar = new JButton("Cancelar atención");
        pAcciones.add(btnGuardar);
        pAcciones.add(btnFinalizar);
        pAcciones.add(btnCancelar);
        centro.add(pAcciones, BorderLayout.SOUTH);
        add(centro, BorderLayout.CENTER);

        btnIniciar.addActionListener(e -> iniciar());
        btnMed.addActionListener(e -> agregarMedicamento());
        btnGuardar.addActionListener(e -> guardar(true));
        btnFinalizar.addActionListener(e -> finalizar());
        btnCancelar.addActionListener(e -> cancelar());
        refrescar();
    }

    private void error(Exception ex) {
        JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }

    private void iniciar() {
        try {
            if (citaActual < 0) {
                throw new Exception("Seleccione una cita de la tabla");
            }
            clinica.iniciarAtencion(citaActual);
            JOptionPane.showMessageDialog(this, "La cita pasó al estado En Atención", "Confirmación", JOptionPane.INFORMATION_MESSAGE);
            int n = citaActual;
            refrescar();
            elegir(n);
        } catch (Exception ex) {
            error(ex);
        }
    }

    private void guardar(boolean avisar) {
        try {
            if (citaActual < 0) {
                throw new Exception("Seleccione una cita de la tabla");
            }
            clinica.guardarAtencion(citaActual, txtDiagnostico.getText(), txtObservaciones.getText(), txtTratamiento.getText());
            if (avisar) {
                JOptionPane.showMessageDialog(this, "Datos de la atención guardados", "Confirmación", JOptionPane.INFORMATION_MESSAGE);
            }
            mostrarResumen();
        } catch (Exception ex) {
            error(ex);
        }
    }

    private void agregarMedicamento() {
        try {
            if (citaActual < 0) {
                throw new Exception("Seleccione una cita de la tabla");
            }
            Object o = cbMedicamento.getSelectedItem();
            String cod = o == null ? null : o.toString().split(" - ")[0];
            clinica.agregarMedicamentoAtencion(citaActual, cod, txtCantidad.getText());
            mostrarResumen();
        } catch (Exception ex) {
            error(ex);
        }
    }

    private void finalizar() {
        try {
            if (citaActual < 0) {
                throw new Exception("Seleccione una cita de la tabla");
            }
            clinica.guardarAtencion(citaActual, txtDiagnostico.getText(), txtObservaciones.getText(), txtTratamiento.getText());
            String[] opciones = {"Boleta", "Factura"};
            int op = JOptionPane.showOptionDialog(this, "Seleccione el tipo de comprobante", "Comprobante",
                    JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, opciones, opciones[0]);
            if (op < 0) {
                return;
            }
            String ruc = "";
            String razon = "";
            if (op == 1) {
                JTextField tRuc = new JTextField();
                JTextField tRazon = new JTextField();
                JPanel p = new JPanel(new GridLayout(2, 2, 5, 5));
                p.add(new JLabel("RUC"));
                p.add(tRuc);
                p.add(new JLabel("Razón social"));
                p.add(tRazon);
                int r = JOptionPane.showConfirmDialog(this, p, "Datos de la factura", JOptionPane.OK_CANCEL_OPTION);
                if (r != JOptionPane.OK_OPTION) {
                    return;
                }
                ruc = tRuc.getText();
                razon = tRazon.getText();
            }
            Comprobante c = clinica.finalizarAtencion(citaActual, op == 1, ruc, razon);
            JTextArea area = new JTextArea(c.getTexto());
            area.setFont(new java.awt.Font(java.awt.Font.MONOSPACED, java.awt.Font.PLAIN, 12));
            area.setEditable(false);
            JOptionPane.showMessageDialog(this, new JScrollPane(area), "Comprobante generado", JOptionPane.INFORMATION_MESSAGE);
            int n = citaActual;
            refrescar();
            elegir(n);
        } catch (Exception ex) {
            error(ex);
        }
    }

    private void cancelar() {
        try {
            if (citaActual < 0) {
                throw new Exception("Seleccione una cita de la tabla");
            }
            clinica.cancelarCita(citaActual);
            int n = citaActual;
            refrescar();
            elegir(n);
        } catch (Exception ex) {
            error(ex);
        }
    }

    private void elegir(int numero) {
        for (int i = 0; i < modelo.getRowCount(); i++) {
            if (Integer.parseInt(modelo.getValueAt(i, 0).toString()) == numero) {
                tabla.setRowSelectionInterval(i, i);
            }
        }
    }

    private void seleccionar() {
        citaActual = Integer.parseInt(modelo.getValueAt(tabla.getSelectedRow(), 0).toString());
        Cita c = clinica.buscarCita(citaActual);
        Mascota m = c.getMascota();
        lblMascota.setText(m.getNombre() + " (" + m.getEspecie() + ", " + m.getPeso() + " kg)");
        lblDosis.setText(String.format("%.2f ml", m.dosisSugerida()));
        AtencionVeterinaria a = clinica.buscarAtencion(citaActual);
        txtDiagnostico.setText(a == null ? "" : a.getDiagnostico());
        txtObservaciones.setText(a == null ? "" : a.getObservaciones());
        txtTratamiento.setText(a == null ? "" : a.getTratamiento());
        mostrarResumen();
    }

    private void mostrarResumen() {
        StringBuilder sb = new StringBuilder();
        AtencionVeterinaria a = clinica.buscarAtencion(citaActual);
        if (a == null) {
            Cita c = clinica.buscarCita(citaActual);
            sb.append("Estado: ").append(c == null ? "" : c.getEstado()).append("\n");
        } else {
            sb.append("Medicamentos:\n");
            for (int i = 0; i < a.getNMedicamentos(); i++) {
                sb.append("  ").append(a.getMedicamento(i).getNombre()).append(" x").append(a.getCantidad(i)).append("\n");
            }
            sb.append("Historial de estados:\n");
            for (String h : a.getHistorial()) {
                sb.append("  ").append(h).append("\n");
            }
        }
        txtResumen.setText(sb.toString());
    }

    @Override
    public void refrescar() {
        modelo.setRowCount(0);
        for (Cita c : clinica.getCitas()) {
            if (c.getVeterinario() == veterinario) {
                modelo.addRow(new Object[]{c.getNumero(), c.getFecha().toString(), c.getHora().toString(),
                    c.getMascota().getNombre(), c.getServicio().getNombre(), c.getEstado()});
            }
        }
        cbMedicamento.removeAllItems();
        for (Medicamento m : clinica.getMedicamentos()) {
            cbMedicamento.addItem(m.getCodigo() + " - " + m.getNombre() + " (stock " + m.getStock() + ")");
        }
    }
}
