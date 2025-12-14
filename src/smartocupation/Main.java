package smartocupation;

import javax.swing.SwingUtilities;
import smartocupation.ui.VentanaPrincipal;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VentanaPrincipal().setVisible(true));
    }
}