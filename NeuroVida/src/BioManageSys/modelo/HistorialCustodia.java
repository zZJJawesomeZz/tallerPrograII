package BioManageSys.modelo;

import java.time.LocalDate;

public class HistorialCustodia {
    private int historialCustodiaID;
    private Equipo equipo;
    private Persona persona;
    private LocalDate fechaAsignacion;
    private LocalDate fechaFinAsignacion;

    public HistorialCustodia(int historialCustodiaID, Equipo equipo, Persona persona, LocalDate fechaAsignacion,
            LocalDate fechaFinAsignacion) {
        this.historialCustodiaID = historialCustodiaID;
        this.equipo = equipo;
        this.persona = persona;
        this.fechaAsignacion = fechaAsignacion;
        this.fechaFinAsignacion = fechaFinAsignacion;
    }

    public int getHistorialCustodiaID() {
        return historialCustodiaID;
    }

    public Equipo getEquipo() {
        return equipo;
    }

    public Persona getPersona() {
        return persona;
    }

    public LocalDate getFechaAsignacion() {
        return fechaAsignacion;
    }

    public LocalDate getFechaFinAsignacion() {
        return fechaFinAsignacion;
    }

    public void setHistorialCustodiaID(int historialCustodiaID) {
        this.historialCustodiaID = historialCustodiaID;
    }

    public void setEquipo(Equipo equipo) {
        this.equipo = equipo;
    }

    public void setPersona(Persona persona) {
        this.persona = persona;
    }

    public void setFechaAsignacion(LocalDate fechaAsignacion) {
        this.fechaAsignacion = fechaAsignacion;
    }

    public void setFechaFinAsignacion(LocalDate fechaFinAsignacion) {
        this.fechaFinAsignacion = fechaFinAsignacion;
    }
}
