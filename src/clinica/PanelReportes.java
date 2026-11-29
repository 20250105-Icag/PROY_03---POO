package clinica;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class PanelReportes extends PanelModulo {

    private Reporte[] reportes;
    private JComboBox<String> cbReporte = new JComboBox<>();
    private JTable tabla = new JTable();

    public PanelReportes(Clinica clinica) {
        reportes = new Reporte[]{new ReporteServicios(clinica), new ReporteIngresos(clinica),
            new ReporteVeterinarios(clinica), new ReporteClientesFrecuentes(clinica)};
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        for (Reporte r : reportes) {
            cbReporte.addItem(r.getTitulo());
        }
        JPanel norte = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel titulo = new JLabel("Reportes gerenciales");
        titulo.setFont(titulo.getFont().deriveFont(java.awt.Font.BOLD, 16f));
        JButton btnGenerar = new JButton("Generar reporte");
        norte.add(titulo);
        norte.add(cbReporte);
        norte.add(btnGenerar);
        add(norte, BorderLayout.NORTH);
        add(new JScrollPane(tabla), BorderLayout.CENTER);
        btnGenerar.addActionListener(e -> refrescar());
        refrescar();
    }

    @Override
    public void refrescar() {
        Reporte r = reportes[cbReporte.getSelectedIndex()];
        tabla.setModel(new DefaultTableModel(r.getDatos(), r.getColumnas()) {
            @Override
            public boolean isCellEditable(int f, int c) {
                return false;
            }
        });
    }
}
