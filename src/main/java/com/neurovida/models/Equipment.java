package com.neurovida.models;

import java.time.LocalDate;

/**
 * Modelo de Equipo Biómedico.
 * Cumple con:
 * 1. Ficha Técnica Detallada (Serial, Calibración, Vida Útil).
 * 2. Categorización (Usa Enum EquipmentType).
 * 3. Ciclo de Vida (Usa Enum EquipmentStatus para trazabilidad).
 */
public class Equipment {
    // 1. Identificación y Ficha Técnica
    private String serial; // No. de serie único
    private String name; // Nombre del equipo
    private LocalDate lastCalibrationDate; // Fecha de última calibración
    private int estimatedUsefulLife; // Vida útil estimada en años

    // 2. Categorización (Requisito: Clasificación por tipo)
    private EquipmentType type;

    // 3. Ciclo de Vida (Requisito: Trazabilidad compra -> baja)
    private EquipmentStatus status;

    public Equipment(String serial, String name, EquipmentType type, LocalDate lastCalibrationDate,
            int estimatedUsefulLife) {
        this.serial = serial;
        this.name = name;
        this.type = type;
        this.lastCalibrationDate = lastCalibrationDate;
        this.estimatedUsefulLife = estimatedUsefulLife;
        this.status = EquipmentStatus.COMPRA; // Estado inicial por defecto: Compra
    }

    // --- Getters y Setters ---

    public String getSerial() {
        return serial;
    }

    public String getName() {
        return name;
    }

    public LocalDate getLastCalibrationDate() {
        return lastCalibrationDate;
    }

    public void setLastCalibrationDate(LocalDate lastCalibrationDate) {
        this.lastCalibrationDate = lastCalibrationDate;
    }

    public int getEstimatedUsefulLife() {
        return estimatedUsefulLife;
    }

    public EquipmentType getType() {
        return type;
    }

    public EquipmentStatus getStatus() {
        return status;
    }

    public void setStatus(EquipmentStatus status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return name + " [" + serial + "] - " + status;
    }
}
