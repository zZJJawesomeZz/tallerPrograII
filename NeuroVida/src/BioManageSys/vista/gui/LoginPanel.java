package BioManageSys.vista.gui;

import BioManageSys.controlador.UsuarioControlador;
import BioManageSys.modelo.Usuario;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class LoginPanel extends JPanel {
    private MainFrame mainFrame;
    private UsuarioControlador controlador;
    private JTextField txtUsuario;
    private JPasswordField txtPassword;
    private JLabel lblMensaje;

    public LoginPanel(MainFrame frame) {
        this.mainFrame = frame;
        this.controlador = new UsuarioControlador();

        setLayout(new GridBagLayout());
        EstiloOscuro.aplicarEstilo(this);

        inicializarComponentes();
    }

    private void inicializarComponentes() {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblTitulo = new JLabel("BIOMANAGE SYS");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblTitulo.setForeground(EstiloOscuro.TEXTO_PRINCIPAL);
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        add(lblTitulo, gbc);

        JLabel lblUser = new JLabel("usuario:");
        lblUser.setForeground(EstiloOscuro.TEXTO_PRINCIPAL);
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        add(lblUser, gbc);

        txtUsuario = new JTextField(20);
        EstiloOscuro.aplicarEstiloCampo(txtUsuario);
        gbc.gridx = 1;
        add(txtUsuario, gbc);

        JLabel lblPass = new JLabel("contrasenna:");
        lblPass.setForeground(EstiloOscuro.TEXTO_PRINCIPAL);
        gbc.gridx = 0;
        gbc.gridy = 2;
        add(lblPass, gbc);

        txtPassword = new JPasswordField(20);
        EstiloOscuro.aplicarEstiloCampo(txtPassword);
        gbc.gridx = 1;
        add(txtPassword, gbc);

        JButton btnLogin = new JButton("ingresar");
        EstiloOscuro.aplicarEstiloBoton(btnLogin);
        btnLogin.addActionListener((ActionEvent e) -> autenticar());

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        add(btnLogin, gbc);

        lblMensaje = new JLabel("");
        lblMensaje.setForeground(EstiloOscuro.TEXTO_ERROR);
        gbc.gridy = 4;
        add(lblMensaje, gbc);
    }

    private void autenticar() {
        String user = txtUsuario.getText();
        String pass = new String(txtPassword.getPassword());

        Usuario usuario = controlador.autenticar(user, pass);

        if (usuario != null) {
            mainFrame.mostrarMenu();
        } else {
            lblMensaje.setText("credenciales incorrectas");
        }
    }
}
