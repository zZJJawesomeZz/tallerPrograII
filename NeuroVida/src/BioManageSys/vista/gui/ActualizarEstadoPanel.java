package BioManageSys.vista.gui;

import BioManageSys.controlador.EquipoControlador;
import javax.swing.*;
import java.awt.*;

public class ActualizarEstadoPanel extends JPanel {
    private MainFrame mainFrame;
    private EquipoControlador controlador;
    private JTextField txtId;
    private JTextField txtNuevoEstado;

    public ActualizarEstadoPanel(MainFrame frame) {
        this.mainFrame = frame;
        this.controlador = new EquipoControlador();
        setLayout(new BorderLayout());
        EstiloOscuro.aplicarEstilo(this);
        inicializarComponentes();
    }

    private void inicializarComponentes() {
        JLabel lblTitulo = new JLabel("actualizar estado de equipo", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitulo.setForeground(EstiloOscuro.TEXTO_PRINCIPAL);
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        add(lblTitulo, BorderLayout.NORTH);

        JPanel panelForm = new JPanel(new GridBagLayout());
        panelForm.setBackground(EstiloOscuro.FONDO_PRINCIPAL);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        JLabel lblId = new JLabel("id del equipo:");
        lblId.setForeground(EstiloOscuro.TEXTO_PRINCIPAL);
        gbc.gridx = 0;
        gbc.gridy = 0;
        panelForm.add(lblId, gbc);

        txtId = new JTextField(20);
        EstiloOscuro.aplicarEstiloCampo(txtId);
        gbc.gridx = 1;
        panelForm.add(txtId, gbc);

        JLabel lblEstado = new JLabel("nuevo estado:");
        lblEstado.setForeground(EstiloOscuro.TEXTO_PRINCIPAL);
        gbc.gridx = 0;
        gbc.gridy = 1;
        panelForm.add(lblEstado, gbc);

        txtNuevoEstado = new JTextField(20);
        EstiloOscuro.aplicarEstiloCampo(txtNuevoEstado);
        gbc.gridx = 1;
        panelForm.add(txtNuevoEstado, gbc);

        add(panelForm, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout());
        panelBotones.setBackground(EstiloOscuro.FONDO_PRINCIPAL);

        JButton btnVolver = new JButton("volver");
        EstiloOscuro.aplicarEstiloBoton(btnVolver);
        btnVolver.setBackground(Color.GRAY);
        btnVolver.addActionListener(e -> mainFrame.mostrarMenu());

        JButton btnActualizar = new JButton("actualizar");
        EstiloOscuro.aplicarEstiloBoton(btnActualizar);
        btnActualizar.addActionListener(e -> actualizar());

        panelBotones.add(btnVolver);
        panelBotones.add(btnActualizar);

        add(panelBotones, BorderLayout.SOUTH);
    }

    private void actualizar() {
        try {
            int id = Integer.parseInt(txtId.getText());
            String estado = txtNuevoEstado.getText();
            controlador.cambiarEstadoEquipo(id, estado);
            JOptionPane.showMessageDialog(this, "solicitud enviada (verifique consola por si acaso)");
            txtId.setText("");
            txtNuevoEstado.setText("");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "id invalido");
        }
    }
}
