package Proyecto_E_D;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JOptionPane.showMessageDialog(
                    null,
                    "Bienvenido a Health Management MX",
                    "Sistema hospitalario",
                    JOptionPane.INFORMATION_MESSAGE
            );

            HospitalServicio servicio = new HospitalServicio();
            VentanaHospital ventana = new VentanaHospital(servicio);

            JFrame frame = new JFrame("Health Management MX - Registro de Pacientes");
            frame.setContentPane(ventana.getPanelPrincipal());
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
