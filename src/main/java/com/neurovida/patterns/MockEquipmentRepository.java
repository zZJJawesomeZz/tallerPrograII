package com.neurovida.patterns;

import com.neurovida.models.Equipment;
import com.neurovida.models.EquipmentStatus;
import com.neurovida.models.EquipmentType;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Mock (Simulacro) de Base de Datos.
 * Guarda los equipos en una lista en memoria RAM (Se borran al cerrar la app).
 */
public class MockEquipmentRepository implements EquipmentRepository {

    private List<Equipment> fakeDb = new ArrayList<>();

    public MockEquipmentRepository() {
        // Datos de prueba iniciales para que la tabla no salga vacía
        fakeDb.add(
                new Equipment("EQ-001", "Resonador Magnético", EquipmentType.DIAGNOSTICO_IMAGEN, LocalDate.now(), 10));
        fakeDb.add(new Equipment("EQ-002", "Monitor Cardíaco", EquipmentType.SOPORTE_VITAL,
                LocalDate.now().minusMonths(6), 5));

        Equipment enMant = new Equipment("EQ-003", "Microscopio", EquipmentType.LABORATORIO_CLINICO,
                LocalDate.of(2023, 1, 15), 7);
        enMant.setStatus(EquipmentStatus.MANTENIMIENTO);
        fakeDb.add(enMant);
    }

    @Override
    public void save(Equipment equipment) {
        fakeDb.add(equipment);
        System.out.println(">>> [MOCK DB] Guardado equipo: " + equipment.getName());
    }

    @Override
    public List<Equipment> findAll() {
        return new ArrayList<>(fakeDb); // Devolver copia para proteger la lista original
    }

    @Override
    public Equipment findBySerial(String serial) {
        return fakeDb.stream()
                .filter(e -> e.getSerial().equals(serial))
                .findFirst()
                .orElse(null);
    }
}
