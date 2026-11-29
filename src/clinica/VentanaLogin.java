package clinica;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class VentanaLogin extends JFrame {

    private Clinica clinica;
    private JTextField txtUsuario = new JTextField();
    private JPasswordField txtClave = new JPasswordField();

    public VentanaLogin(Clinica clinica) {
        this.clinica = clinica;
        setTitle("Clínica Veterinaria Patitas Felices - Inicio de sesión");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        JLabel titulo = new JLabel("Patitas Felices", JLabel.CENTER);
        titulo.setFont(titulo.getFont().deriveFont(java.awt.Font.BOLD, 22f));
        add(titulo, BorderLayout.NORTH);
        JPanel form = new JPanel(new GridLayout(2, 2, 8, 8));
        form.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        form.add(new JLabel("Usuario"));
        form.add(txtUsuario);
        form.add(new JLabel("Contraseña"));
        form.add(txtClave);
        add(form, BorderLayout.CENTER);
        JButton btnIngresar = new JButton("Ingresar");
        JPanel sur = new JPanel();
        sur.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        sur.add(btnIngresar);
        add(sur, BorderLayout.SOUTH);
        btnIngresar.addActionListener(e -> ingresar());
        txtClave.addActionListener(e -> ingresar());
        getRootPane().setDefaultButton(btnIngresar);
        setSize(400, 230);
        setLocationRelativeTo(null);
    }

    private void ingresar() {
        Empleado e = clinica.autenticar(txtUsuario.getText().trim(), new String(txtClave.getPassword()));
        if (e == null) {
            JOptionPane.showMessageDialog(this, "Usuario o contraseña incorrectos", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        new VentanaPrincipal(clinica, e).setVisible(true);
        dispose();
    }
}
