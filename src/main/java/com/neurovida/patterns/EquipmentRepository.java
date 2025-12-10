package com.neurovida.patterns;

import com.neurovida.models.Equipment;
import java.util.List;

/**
 * Interface Repository.
 * Define las operaciones que se pueden hacer con la base de datos de Equipos.
 * Tu compañero implementará la versión "SQL", nosotros usaremos la versión
 * "Mock".
 */
public interface EquipmentRepository {
    void save(Equipment equipment);

    List<Equipment> findAll();

    Equipment findBySerial(String serial);
}
