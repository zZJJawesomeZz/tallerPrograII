package com.neurovida.views;

import javax.swing.JFrame;
import javax.swing.JTabbedPane;
import javax.swing.JPanel;
import javax.swing.JLabel;
import java.awt.BorderLayout;

/**
 * Ventana Principal de la Aplicación.
 * Actúa como contenedor para los diferentes módulos (Pestañas).
 */
public class MainFrame extends JFrame {

    public MainFrame() {
        setTitle("BioManage Sys - NeuroVida");
        setSize(1024, 768);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Centrar en pantalla
        setLayout(new BorderLayout());

        // Sistema de Pestañas
        JTabbedPane tabbedPane = new JTabbedPane();

        // Pestaña 1: Inventario (Módulo Real)
        tabbedPane.addTab("Inventario de Equipos", new InventoryPanel());

        // Pestaña 2: Mantenimiento (Placeholder del compañero)
        JPanel maintenancePlaceholder = new JPanel();
        maintenancePlaceholder.add(new JLabel("Aquí irá el Módulo de Mantenimiento (En construcción)"));
        tabbedPane.addTab("Mantenimiento", maintenancePlaceholder);

        add(tabbedPane, BorderLayout.CENTER);
    }
}
