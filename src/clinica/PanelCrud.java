package clinica;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.JTextField;

public abstract class PanelCrud extends PanelModulo {

    protected Clinica clinica;
    protected JComponent[] campos;
    protected DefaultTableModel modelo;
    protected JTable tabla;

    public PanelCrud(Clinica clinica, String titulo, String[] etiquetas, JComponent[] campos, String[] columnas) {
        this.clinica = clinica;
        this.campos = campos;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel formulario = new JPanel(new GridLayout(etiquetas.length, 2, 5, 5));
        for (int i = 0; i < etiquetas.length; i++) {
            formulario.add(new JLabel(etiquetas[i]));
            formulario.add(campos[i]);
        }
        JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnRegistrar = new JButton("Registrar");
        JButton btnModificar = new JButton("Modificar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnLimpiar = new JButton("Limpiar");
        botones.add(btnRegistrar);
        botones.add(btnModificar);
        botones.add(btnEliminar);
        botones.add(btnLimpiar);

        JPanel norte = new JPanel(new BorderLayout(5, 5));
        JLabel lblTitulo = new JLabel(titulo);
        lblTitulo.setFont(lblTitulo.getFont().deriveFont(java.awt.Font.BOLD, 16f));
        norte.add(lblTitulo, BorderLayout.NORTH);
        norte.add(formulario, BorderLayout.CENTER);
        norte.add(botones, BorderLayout.SOUTH);
        add(norte, BorderLayout.NORTH);

        modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
        tabla = new JTable(modelo);
        tabla.getSelectionModel().addListSelectionListener(e -> {
            int fila = tabla.getSelectedRow();
            if (!e.getValueIsAdjusting() && fila >= 0) {
                seleccionar(fila);
            }
        });
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        btnRegistrar.addActionListener(e -> ejecutar(0));
        btnModificar.addActionListener(e -> ejecutar(1));
        btnEliminar.addActionListener(e -> ejecutar(2));
        btnLimpiar.addActionListener(e -> limpiar());
    }

    private void ejecutar(int accion) {
        try {
            if (accion == 0) {
                agregar();
            } else if (accion == 1) {
                if (tabla.getSelectedRow() < 0) {
                    throw new Exception("Seleccione un registro de la tabla para modificarlo");
                }
                modificar();
            } else {
                if (tabla.getSelectedRow() < 0) {
                    throw new Exception("Seleccione un registro de la tabla para eliminarlo");
                }
                int r = JOptionPane.showConfirmDialog(this, "¿Seguro que desea eliminar el registro?", "Confirmar", JOptionPane.YES_NO_OPTION);
                if (r != JOptionPane.YES_OPTION) {
                    return;
                }
                eliminar();
            }
            String[] mensajes = {"Registro agregado correctamente", "Registro modificado correctamente", "Registro eliminado correctamente"};
            JOptionPane.showMessageDialog(this, mensajes[accion], "Confirmación", JOptionPane.INFORMATION_MESSAGE);
            refrescar();
            limpiar();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    protected String texto(int i) {
        JComponent c = campos[i];
        if (c instanceof JPasswordField) {
            return new String(((JPasswordField) c).getPassword());
        }
        if (c instanceof JTextField) {
            return ((JTextField) c).getText();
        }
        return String.valueOf(((JComboBox<?>) c).getSelectedItem());
    }

    protected void poner(int i, String valor) {
        JComponent c = campos[i];
        if (c instanceof JTextField) {
            ((JTextField) c).setText(valor);
        } else {
            ((JComboBox<?>) c).setSelectedItem(valor);
        }
    }

    protected void limpiar() {
        tabla.clearSelection();
        for (int i = 0; i < campos.length; i++) {
            if (campos[i] instanceof JTextField) {
                ((JTextField) campos[i]).setText("");
            } else if (campos[i] instanceof JComboBox) {
                ((JComboBox<?>) campos[i]).setSelectedIndex(0);
            }
        }
    }

    protected void seleccionar(int fila) {
        for (int i = 0; i < campos.length && i < modelo.getColumnCount(); i++) {
            Object v = modelo.getValueAt(fila, i);
            poner(i, v == null ? "" : v.toString());
        }
    }

    protected abstract void agregar() throws Exception;

    protected abstract void modificar() throws Exception;

    protected abstract void eliminar() throws Exception;
}
