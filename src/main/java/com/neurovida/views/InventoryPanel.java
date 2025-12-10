package com.neurovida.views;

import com.neurovida.controllers.InventoryController;
import com.neurovida.models.Equipment;
import com.neurovida.models.EquipmentType;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class InventoryPanel extends JPanel {

    private InventoryController controller;
    private JTable tablaEquipos;
    private DefaultTableModel modeloTabla;

    // Campos del formulario
    private JTextField txtSerial, txtNombre, txtVidaUtil;
    private JComboBox<EquipmentType> cmbTipo;

    public InventoryPanel() {
        controller = new InventoryController();
        setLayout(new BorderLayout());

        // 1. Panel Superior (Formulario)
        JPanel panelFormulario = new JPanel(new GridLayout(5, 2, 5, 5));

        panelFormulario.add(new JLabel("Serial:"));
        txtSerial = new JTextField();
        panelFormulario.add(txtSerial);

        panelFormulario.add(new JLabel("Nombre:"));
        txtNombre = new JTextField();
        panelFormulario.add(txtNombre);

        panelFormulario.add(new JLabel("Tipo:"));
        cmbTipo = new JComboBox<>(EquipmentType.values());
        panelFormulario.add(cmbTipo);

        panelFormulario.add(new JLabel("Vida Útil (Años):"));
        txtVidaUtil = new JTextField();
        panelFormulario.add(txtVidaUtil);

        JButton btnGuardar = new JButton("Registrar Equipo");
        btnGuardar.addActionListener(e -> guardarEquipo());
        panelFormulario.add(btnGuardar);

        add(panelFormulario, BorderLayout.NORTH);

        // 2. Panel Central (Tabla)
        String[] columnas = { "Serial", "Nombre", "Tipo", "Estado", "Vida Útil" };
        modeloTabla = new DefaultTableModel(columnas, 0);
        tablaEquipos = new JTable(modeloTabla);
        add(new JScrollPane(tablaEquipos), BorderLayout.CENTER);

        // 3. Cargar datos iniciales
        cargarTabla();
    }

    private void guardarEquipo() {
        try {
            String serial = txtSerial.getText();
            String nombre = txtNombre.getText();
            EquipmentType tipo = (EquipmentType) cmbTipo.getSelectedItem();
            int vida = Integer.parseInt(txtVidaUtil.getText());

            controller.registrarEquipo(serial, nombre, tipo, vida);

            JOptionPane.showMessageDialog(this, "Equipo guardado éxito!");
            cargarTabla(); // Refrescar la tabla
            limpiarFormulario();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Error: La vida útil debe ser un número.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al guardar: " + ex.getMessage());
        }
    }

    private void cargarTabla() {
        modeloTabla.setRowCount(0); // Limpiar filas anteriores
        List<Equipment> lista = controller.obtenerTodos();

        for (Equipment e : lista) {
            Object[] fila = {
                    e.getSerial(),
                    e.getName(),
                    e.getType(),
                    e.getStatus(),
                    e.getEstimatedUsefulLife()
            };
            modeloTabla.addRow(fila);
        }
    }

    private void limpiarFormulario() {
        txtSerial.setText("");
        txtNombre.setText("");
        txtVidaUtil.setText("");
    }
}
