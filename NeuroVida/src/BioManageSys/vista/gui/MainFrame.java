package BioManageSys.vista.gui;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    private CardLayout cardLayout;
    private JPanel mainPanel;

    public MainFrame() {
        setTitle("BioManage Sys - NeuroVida (Modo Grafico)");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        LoginPanel loginPanel = new LoginPanel(this);
        MenuPrincipalPanel menuPanel = new MenuPrincipalPanel(this);
        InventarioPanel inventarioPanel = new InventarioPanel(this);
        RegistroPanel registroPanel = new RegistroPanel(this);
        ActualizarEstadoPanel actualizarPanel = new ActualizarEstadoPanel(this);
        ReportesPanel reportesPanel = new ReportesPanel(this);

        mainPanel.add(loginPanel, "LOGIN");
        mainPanel.add(menuPanel, "MENU");
        mainPanel.add(inventarioPanel, "INVENTARIO");
        mainPanel.add(registroPanel, "REGISTRO");
        mainPanel.add(actualizarPanel, "A_ESTADO");
        mainPanel.add(reportesPanel, "REPORTES");

        add(mainPanel);

        mostrarLogin();
    }

    public void mostrarLogin() {
        cardLayout.show(mainPanel, "LOGIN");
    }

    public void mostrarMenu() {
        cardLayout.show(mainPanel, "MENU");
    }

    public void mostrarInventario() {
        cardLayout.show(mainPanel, "INVENTARIO");
    }

    public void mostrarRegistro() {
        cardLayout.show(mainPanel, "REGISTRO");
    }

    public void mostrarActualizarEstado() {
        cardLayout.show(mainPanel, "A_ESTADO");
    }

    public void mostrarReportes() {
        cardLayout.show(mainPanel, "REPORTES");
    }
}
