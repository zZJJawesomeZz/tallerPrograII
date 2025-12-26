package BioManageSys.vista.gui;

import javax.swing.*;
import java.awt.*;

public class MenuPrincipalPanel extends JPanel {
    private MainFrame mainFrame;

    public MenuPrincipalPanel(MainFrame frame) {
        this.mainFrame = frame;
        setLayout(new GridBagLayout());
        EstiloOscuro.aplicarEstilo(this);
        inicializarComponentes();
    }

    private void inicializarComponentes() {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;

        JLabel lblTitulo = new JLabel("BIOMANAGE SYS - MENU PRINCIPAL");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblTitulo.setForeground(EstiloOscuro.TEXTO_PRINCIPAL);
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);

        gbc.gridy = 0;
        add(lblTitulo, gbc);

        JButton btnInventario = crearBotonMenu("1. ver inventario de equipos");
        btnInventario.addActionListener(e -> mainFrame.mostrarInventario());
        gbc.gridy = 1;
        add(btnInventario, gbc);

        JButton btnRegistrar = crearBotonMenu("2. registrar nuevo equipo");
        btnRegistrar.addActionListener(e -> mainFrame.mostrarRegistro());
        gbc.gridy = 2;
        add(btnRegistrar, gbc);

        JButton btnEstado = crearBotonMenu("3. actualizar estado");
        btnEstado.addActionListener(e -> mainFrame.mostrarActualizarEstado());
        gbc.gridy = 3;
        add(btnEstado, gbc);

        JButton btnReportes = crearBotonMenu("4. reportes y archivos");
        btnReportes.addActionListener(e -> mainFrame.mostrarReportes());
        gbc.gridy = 4;
        add(btnReportes, gbc);

        JButton btnSalir = crearBotonMenu("5. salir");
        btnSalir.setBackground(EstiloOscuro.TEXTO_ERROR);
        btnSalir.addActionListener(e -> System.exit(0));
        gbc.gridy = 5;
        add(btnSalir, gbc);
    }

    private JButton crearBotonMenu(String texto) {
        JButton btn = new JButton(texto);
        EstiloOscuro.aplicarEstiloBoton(btn);
        btn.setPreferredSize(new Dimension(300, 50));
        return btn;
    }
}
