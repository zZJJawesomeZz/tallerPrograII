package BioManageSys.vista.gui;

import BioManageSys.controlador.EquipoControlador;
import BioManageSys.controlador.GestorArchivos;
import BioManageSys.modelo.Equipo;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class ReportesPanel extends JPanel {
    private MainFrame mainFrame;
    private EquipoControlador controlador;

    public ReportesPanel(MainFrame frame) {
        this.mainFrame = frame;
        this.controlador = new EquipoControlador();
        setLayout(new GridBagLayout());
        EstiloOscuro.aplicarEstilo(this);
        inicializarComponentes();
    }

    private void inicializarComponentes() {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;

        JLabel lblTitulo = new JLabel("REPORTES Y ARCHIVOS");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblTitulo.setForeground(EstiloOscuro.TEXTO_PRINCIPAL);
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridy = 0;
        add(lblTitulo, gbc);

        JButton btnFiltro = crearBoton("1. filtrar por departamento (ver consola)");
        btnFiltro.addActionListener(e -> {
            String depto = JOptionPane.showInputDialog("ingrese departamento:");
            if (depto != null) {
                List<Equipo> filtrados = controlador.filtrarEquiposPorDepartamento(depto);
                JOptionPane.showMessageDialog(this,
                        "se encontraron " + filtrados.size() + " equipos (detalles en consola)");
                System.out.println("--- filtro gui ---");
                filtrados.forEach(eq -> System.out.println(eq.getNombreEquipo()));
            }
        });
        gbc.gridy = 1;
        add(btnFiltro, gbc);

        JButton btnCsv = crearBoton("2. exportar inventario a csv");
        btnCsv.addActionListener(e -> {
            String nombre = JOptionPane.showInputDialog("nombre archivo:");
            if (nombre != null) {
                BioManageSys.patrones.GeneradorReporte repo = BioManageSys.patrones.ReporteFactory
                        .crearGenerador("csv");
                if (repo != null)
                    repo.generarReporte(controlador.obtenerTodosLosEquipos(), nombre);
                JOptionPane.showMessageDialog(this, "exportacion csv completada");
            }
        });
        gbc.gridy = 2;
        add(btnCsv, gbc);

        JButton btnJson = crearBoton("3. exportar inventario a json");
        btnJson.addActionListener(e -> {
            String nombre = JOptionPane.showInputDialog("nombre archivo:");
            if (nombre != null) {
                BioManageSys.patrones.GeneradorReporte repo = BioManageSys.patrones.ReporteFactory
                        .crearGenerador("json");
                if (repo != null)
                    repo.generarReporte(controlador.obtenerTodosLosEquipos(), nombre);
                JOptionPane.showMessageDialog(this, "exportacion json completada");
            }
        });
        gbc.gridy = 3;
        add(btnJson, gbc);

        JButton btnImportar = crearBoton("4. importar desde csv");
        btnImportar.addActionListener(e -> {
            String ruta = JOptionPane.showInputDialog("ruta del archivo csv:");
            if (ruta != null) {
                GestorArchivos gestor = new GestorArchivos();
                gestor.cargarInventarioDesdeCSV(ruta, controlador);
                JOptionPane.showMessageDialog(this, "proceso de carga finalizado");
            }
        });
        gbc.gridy = 4;
        add(btnImportar, gbc);

        JButton btnVolver = crearBoton("volver al menu principal");
        btnVolver.setBackground(Color.GRAY);
        btnVolver.addActionListener(e -> mainFrame.mostrarMenu());
        gbc.gridy = 5;
        add(btnVolver, gbc);
    }

    private JButton crearBoton(String texto) {
        JButton btn = new JButton(texto);
        EstiloOscuro.aplicarEstiloBoton(btn);
        btn.setPreferredSize(new Dimension(300, 45));
        return btn;
    }
}
