package clinica;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;

public class VentanaPrincipal extends JFrame {

    private Clinica clinica;
    private Empleado empleado;
    private CardLayout cartas = new CardLayout();
    private JPanel contenido = new JPanel(cartas);
    private PanelModulo[] paneles;
    private String[] nombres;

    public VentanaPrincipal(Clinica clinica, Empleado empleado) {
        this.clinica = clinica;
        this.empleado = empleado;
        setTitle("Patitas Felices - " + empleado.getNombreCompleto() + " (" + empleado.getRol() + ")");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        nombres = empleado.getModulos();
        paneles = new PanelModulo[nombres.length];
        JMenuBar barra = new JMenuBar();
        JMenu menuModulos = new JMenu("Módulos");
        for (int i = 0; i < nombres.length; i++) {
            paneles[i] = crearPanel(nombres[i]);
            contenido.add(paneles[i], nombres[i]);
            JMenuItem item = new JMenuItem(nombres[i]);
            final int pos = i;
            item.addActionListener(e -> mostrar(pos));
            menuModulos.add(item);
        }
        JMenu menuSesion = new JMenu("Sesión");
        JMenuItem cerrar = new JMenuItem("Cerrar sesión");
        JMenuItem salir = new JMenuItem("Salir");
        cerrar.addActionListener(e -> {
            new VentanaLogin(clinica).setVisible(true);
            dispose();
        });
        salir.addActionListener(e -> System.exit(0));
        menuSesion.add(cerrar);
        menuSesion.add(salir);
        barra.add(menuModulos);
        barra.add(menuSesion);
        setJMenuBar(barra);

        JLabel bienvenida = new JLabel("  Bienvenido(a) " + empleado.getNombreCompleto() + " - Rol: " + empleado.getRol());
        add(bienvenida, BorderLayout.NORTH);
        add(contenido, BorderLayout.CENTER);
        mostrar(0);
        setSize(1000, 650);
        setLocationRelativeTo(null);
    }

    private PanelModulo crearPanel(String nombre) {
        switch (nombre) {
            case "Empleados":
                return new PanelEmpleados(clinica, empleado.getDni());
            case "Servicios":
                return new PanelServicios(clinica);
            case "Medicamentos":
                return new PanelMedicamentos(clinica);
            case "Reportes":
                return new PanelReportes(clinica);
            case "Clientes":
                return new PanelClientes(clinica);
            case "Mascotas":
                return new PanelMascotas(clinica);
            case "Citas":
                return new PanelCitas(clinica);
            default:
                return new PanelAtencion(clinica, (Veterinario) empleado);
        }
    }

    private void mostrar(int pos) {
        paneles[pos].refrescar();
        cartas.show(contenido, nombres[pos]);
    }
}
