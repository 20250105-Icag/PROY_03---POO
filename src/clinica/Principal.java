package clinica;

import javax.swing.SwingUtilities;

public class Principal {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VentanaLogin(new Clinica()).setVisible(true));
    }
}
