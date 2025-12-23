package BioManageSys.modelo;

public class Incidencia
{
    private int incidenciaID;
    private int equipoID;
    private int personaID;
    private String fechaReporteIncidencia;
    private String descripcionIncidencia;
    private String fechaInicioReparacionIncidencia;
    private String fechaFinReparacionIncidencia;
    private float costoReparacionIncidencia;

    public Incidencia(int incidenciaID, int equipoID, int personaID, String fechaFinReparacionIncidencia, String descripcionIncidencia, String fechaInicioReparacionIncidencia, String fechaReporteIncidencia, float costoReparacionIncidencia)
        {
            this.incidenciaID = incidenciaID;
            this.equipoID = equipoID;
            this.personaID = personaID;
            this.fechaReporteIncidencia = fechaReporteIncidencia;
            this.descripcionIncidencia = descripcionIncidencia;
            this.fechaInicioReparacionIncidencia = fechaInicioReparacionIncidencia;
            this.fechaFinReparacionIncidencia = fechaFinReparacionIncidencia;
            this.costoReparacionIncidencia = costoReparacionIncidencia;
        }

    public int getIncidenciaID()
        {
            return incidenciaID;
        }

    public int getEquipoID()
        {
            return equipoID;
        }

    public int getPersonaID()
        {
            return personaID;
        }

    public String getFechaReporteIncidencia()
        {
            return fechaReporteIncidencia;
        }

        public String getDescripcionIncidencia()
        {
            return descripcionIncidencia;
        }

    public String getFechaInicioReparacionIncidencia()
        {
            return fechaInicioReparacionIncidencia;
        }

    public String getFechaFinReparacionIncidencia()
        {
            return fechaFinReparacionIncidencia;
        }

    public float getCostoReparacionIncidencia()
        {
            return costoReparacionIncidencia;
        }

    public void setIncidenciaID(int incidenciaID)
        {
            this.incidenciaID = incidenciaID;
        }

    public void setEquipoID(int equipoID)
    {
        this.equipoID = equipoID;
    }

    public void setPersonaID(int personaID)
        {
            this.personaID = personaID;
        }

    public void setFechaReporteIncidencia(String fechaReporteIncidencia)
        {
            this.fechaReporteIncidencia = fechaReporteIncidencia;
        }

    public void setDescripcionIncidencia(String descripcionIncidencia)
        {
            this.descripcionIncidencia = descripcionIncidencia;
        }

    public void setFechaInicioReparacionIncidencia(String fechaInicioReparacionIncidencia)
        {
            this.fechaInicioReparacionIncidencia = fechaInicioReparacionIncidencia;
        }

    public void setFechaFinReparacionIncidencia(String fechaFinReparacionIncidencia)
        {
            this.fechaFinReparacionIncidencia = fechaFinReparacionIncidencia;
        }

    public void setCostoReparacionIncidencia(float costoReparacionIncidencia)
        {
            this.costoReparacionIncidencia = costoReparacionIncidencia;
        }
}
