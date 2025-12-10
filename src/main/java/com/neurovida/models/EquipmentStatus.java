package com.neurovida.models;

public enum EquipmentStatus {
    COMPRA("En Proceso de Compra"),
    OPERATIVO("Operativo"),
    MANTENIMIENTO("En Mantenimiento"),
    BAJA_OBSOLESCENCIA("Baja por Obsolescencia"),
    BAJA_FALLO("Baja por Fallo Irreparable");

    private String displayName;

    EquipmentStatus(String displayName) {
        this.displayName = displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
