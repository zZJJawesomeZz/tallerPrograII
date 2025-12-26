package BioManageSys.vista.gui;

import javax.swing.*;
import java.awt.*;

public class EstiloOscuro {
    public static final Color FONDO_PRINCIPAL = new Color(40, 40, 45);
    public static final Color FONDO_SECUNDARIO = new Color(60, 63, 65);
    public static final Color TEXTO_PRINCIPAL = new Color(220, 220, 220);
    public static final Color ACENTO = new Color(75, 110, 175);
    public static final Color TEXTO_ERROR = new Color(255, 100, 100);

    public static void aplicarEstilo(JComponent componente) {
        componente.setBackground(FONDO_PRINCIPAL);
        componente.setForeground(TEXTO_PRINCIPAL);
    }

    public static void aplicarEstiloBoton(JButton boton) {
        boton.setBackground(ACENTO);
        boton.setForeground(Color.WHITE);
        boton.setFocusPainted(false);
        boton.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        boton.setFont(new Font("Segoe UI", Font.BOLD, 14));
    }

    public static void aplicarEstiloCampo(JTextField campo) {
        campo.setBackground(FONDO_SECUNDARIO);
        campo.setForeground(TEXTO_PRINCIPAL);
        campo.setCaretColor(TEXTO_PRINCIPAL);
        campo.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, ACENTO));
        campo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    }
}
