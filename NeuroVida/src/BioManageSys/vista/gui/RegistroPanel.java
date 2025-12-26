package BioManageSys.vista.gui;

import BioManageSys.controlador.EquipoControlador;
import BioManageSys.modelo.*;
import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;

public class RegistroPanel extends JPanel {
    private MainFrame mainFrame;
    private EquipoControlador controlador;

    private JTextField txtId;
    private JTextField txtNombre;
    private JTextField txtCosto;
    private JTextField txtVidaUtil;

    public RegistroPanel(MainFrame frame) {
        this.mainFrame = frame;
        this.controlador = new EquipoControlador();
        setLayout(new BorderLayout());
        EstiloOscuro.aplicarEstilo(this);

        inicializarComponentes();
    }

    private void inicializarComponentes() {
        JLabel lblTitulo = new JLabel("registro de nuevo equipo", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitulo.setForeground(EstiloOscuro.TEXTO_PRINCIPAL);
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        add(lblTitulo, BorderLayout.NORTH);

        JPanel panelForm = new JPanel(new GridBagLayout());
        panelForm.setBackground(EstiloOscuro.FONDO_PRINCIPAL);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        agregarCampo(panelForm, gbc, 0, "id del equipo:", txtId = new JTextField(20));
        agregarCampo(panelForm, gbc, 1, "nombre:", txtNombre = new JTextField(20));
        agregarCampo(panelForm, gbc, 2, "costo (usd):", txtCosto = new JTextField(20));

        agregarCampo(panelForm, gbc, 3, "vida util (annos):", txtVidaUtil = new JTextField(20));

        add(panelForm, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 20));
        panelBotones.setBackground(EstiloOscuro.FONDO_PRINCIPAL);

        JButton btnGuardar = new JButton("guardar equipo");
        EstiloOscuro.aplicarEstiloBoton(btnGuardar);
        btnGuardar.addActionListener(e -> guardarEquipo());

        JButton btnVolver = new JButton("volver");
        EstiloOscuro.aplicarEstiloBoton(btnVolver);
        btnVolver.setBackground(Color.GRAY);
        btnVolver.addActionListener(e -> mainFrame.mostrarMenu());

        panelBotones.add(btnVolver);
        panelBotones.add(btnGuardar);

        add(panelBotones, BorderLayout.SOUTH);
    }

    private void agregarCampo(JPanel panel, GridBagConstraints gbc, int fila, String etiqueta, JTextField campo) {
        JLabel lbl = new JLabel(etiqueta);
        lbl.setForeground(EstiloOscuro.TEXTO_PRINCIPAL);
        gbc.gridx = 0;
        gbc.gridy = fila;
        panel.add(lbl, gbc);

        EstiloOscuro.aplicarEstiloCampo(campo);
        gbc.gridx = 1;
        panel.add(campo, gbc);
    }

    private void guardarEquipo() {
        try {
            int id = Integer.parseInt(txtId.getText());
            String nombre = txtNombre.getText();
            float costo = Float.parseFloat(txtCosto.getText());
            int vida = Integer.parseInt(txtVidaUtil.getText());

            Categoria catMock = new Categoria(1, "general");
            Departamento deptoMock = new Departamento(1, "general");
            Persona personaMock = new Persona(1, deptoMock, "tecnico", 12345, "encargado");

            Equipo nuevo = new Equipo(id, catMock, deptoMock, personaMock, nombre, costo, LocalDate.now(), vida,
                    "operativo");

            controlador.registrarNuevoEquipo(nuevo);
            JOptionPane.showMessageDialog(this, "equipo registrado con exito");

            txtId.setText("");
            txtNombre.setText("");
            txtCosto.setText("");
            txtVidaUtil.setText("");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "error: verifique que los campos numericos sean correctos");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "error al guardar: " + ex.getMessage());
        }
    }
}
