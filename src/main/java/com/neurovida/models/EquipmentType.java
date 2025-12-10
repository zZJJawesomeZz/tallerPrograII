package com.neurovida.models;

public enum EquipmentType {
    DIAGNOSTICO_IMAGEN("Diagnóstico por Imagen"),
    SOPORTE_VITAL("Soporte Vital"),
    LABORATORIO_CLINICO("Laboratorio Clínico"),
    MUEBLERIA_MEDICA("Mueblería Médica");

    private String displayName;

    EquipmentType(String displayName) {
        this.displayName = displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
