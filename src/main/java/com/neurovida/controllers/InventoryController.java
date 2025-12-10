package com.neurovida.controllers;

import com.neurovida.models.Equipment;
import com.neurovida.models.EquipmentType;
import com.neurovida.patterns.EquipmentRepository;
import com.neurovida.patterns.MockEquipmentRepository;
import java.time.LocalDate;
import java.util.List;

/**
 * Controlador del Inventario.
 * Gestiona la lógica entre la Vista (InventoryPanel) y los Datos (Repository).
 */
public class InventoryController {

    private EquipmentRepository repository;

    public InventoryController() {
        // En un futuro, aquí podríamos usar un 'Factory' para decidir qué repositorio
        // usar.
        // Por ahora, instanciamos directamente el Mock.
        this.repository = new MockEquipmentRepository();
    }

    public List<Equipment> obtenerTodos() {
        return repository.findAll();
    }

    public void registrarEquipo(String serial, String nombre, EquipmentType tipo, int vidaUtil) {
        // Validaciones de negocio
        if (serial == null || serial.isEmpty())
            return;
        if (nombre == null || nombre.isEmpty())
            return;

        // Crear el objeto (Por defecto fecha calibración hoy)
        Equipment nuevo = new Equipment(serial, nombre, tipo, LocalDate.now(), vidaUtil);

        // Guardar
        repository.save(nuevo);
    }
}
