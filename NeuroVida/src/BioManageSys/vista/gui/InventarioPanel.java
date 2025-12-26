package BioManageSys.vista.gui;

import BioManageSys.controlador.EquipoControlador;
import BioManageSys.modelo.Equipo;
import BioManageSys.patrones.Observador;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.util.List;

public class InventarioPanel extends JPanel implements Observador {
    private MainFrame mainFrame;
    private EquipoControlador controlador;
    private JTable tablaEquipos;
    private DefaultTableModel modeloTabla;

    public InventarioPanel(MainFrame frame) {
        this.mainFrame = frame;
        this.controlador = new EquipoControlador();
        this.controlador.agregarObservador(this);

        setLayout(new BorderLayout());
        EstiloOscuro.aplicarEstilo(this);

        inicializarComponentes();
        cargarDatos();
    }

    private void inicializarComponentes() {
        JPanel panelTop = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelTop.setBackground(EstiloOscuro.FONDO_PRINCIPAL);

        JButton btnVolver = new JButton("< volver");
        EstiloOscuro.aplicarEstiloBoton(btnVolver);
        btnVolver.setBackground(Color.GRAY);
        btnVolver.addActionListener(e -> mainFrame.mostrarMenu());
        panelTop.add(btnVolver);

        JLabel lblTitulo = new JLabel("  listado de inventario");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitulo.setForeground(EstiloOscuro.TEXTO_PRINCIPAL);
        panelTop.add(lblTitulo);

        JButton btnActualizar = new JButton("refrescar datos");
        EstiloOscuro.aplicarEstiloBoton(btnActualizar);
        btnActualizar.addActionListener(e -> cargarDatos());
        panelTop.add(btnActualizar);

        add(panelTop, BorderLayout.NORTH);

        String[] columnas = { "id", "nombre", "estado", "costo usd", "departamento" };
        modeloTabla = new DefaultTableModel(columnas, 0);
        tablaEquipos = new JTable(modeloTabla);

        configurarEstiloTabla();

        JScrollPane scrollPane = new JScrollPane(tablaEquipos);
        scrollPane.getViewport().setBackground(EstiloOscuro.FONDO_SECUNDARIO);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        add(scrollPane, BorderLayout.CENTER);
    }

    private void configurarEstiloTabla() {
        tablaEquipos.setBackground(EstiloOscuro.FONDO_SECUNDARIO);
        tablaEquipos.setForeground(EstiloOscuro.TEXTO_PRINCIPAL);
        tablaEquipos.setGridColor(Color.GRAY);
        tablaEquipos.setRowHeight(25);
        tablaEquipos.getTableHeader().setBackground(EstiloOscuro.FONDO_PRINCIPAL);
        tablaEquipos.getTableHeader().setForeground(EstiloOscuro.TEXTO_PRINCIPAL);

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        centerRenderer.setBackground(EstiloOscuro.FONDO_SECUNDARIO);
        centerRenderer.setForeground(EstiloOscuro.TEXTO_PRINCIPAL);

        for (int i = 0; i < tablaEquipos.getColumnCount(); i++) {
            tablaEquipos.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }
    }

    public void cargarDatos() {
        modeloTabla.setRowCount(0);
        List<Equipo> equipos = controlador.obtenerTodosLosEquipos();
        for (Equipo e : equipos) {
            Object[] fila = {
                    e.getEquipoID(),
                    e.getNombreEquipo(),
                    e.getEstado(),
                    e.getCostoCompraUSD(),
                    e.getDepartamento() != null ? e.getDepartamento().getNombreDepartamento() : "n/a"
            };
            modeloTabla.addRow(fila);
        }
    }

    private void exportarCsv() {
        BioManageSys.patrones.GeneradorReporte repo = BioManageSys.patrones.ReporteFactory.crearGenerador("csv");
        if (repo != null) {
            repo.generarReporte(controlador.obtenerTodosLosEquipos(), "reporte_gui");
            JOptionPane.showMessageDialog(this, "reporte generado como reporte_gui.csv");
        }
    }

    @Override
    public void notificar(String mensaje) {
        JOptionPane.showMessageDialog(this, "alerta sistema: " + mensaje);
        cargarDatos();
    }
}
