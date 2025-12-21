package BioManageSys.modelo;

public class HistorialCustodia
    {
        private int historialCustodiaID;
        private int equipoID;
        private int personaID;
        private String fechaAsignacion;
        private String fechaFinAsignacion;

        public HistorialCustodia(int historialCustodiaID, int equipoID, int personaID, String fechaAsignacion, String fechaFinAsignacion)
            {
                this.historialCustodiaID = historialCustodiaID;
                this.equipoID = equipoID;
                this.personaID = personaID;
                this.fechaAsignacion = fechaAsignacion;
                this.fechaFinAsignacion = fechaFinAsignacion;
            }

        public int getHistorialCustodiaID()
            {
                return historialCustodiaID;
            }

        public int  getEquipoID()
            {
                return equipoID;
            }

        public int getPersonaID()
            {
                return personaID;
            }

        public String getFechaAsignacion()
            {
                return fechaAsignacion;
            }

        public String getFechaFinAsignacion()
            {
                return fechaFinAsignacion;
            }

        public void setHistorialCustodiaID(int historialCustodiaID)
            {
                this.historialCustodiaID = historialCustodiaID;
            }

        public void setEquipoID(int equipoID)
            {
                this.equipoID = equipoID;
            }

        public void  setPersonaID(int personaID)
            {
                this.personaID = personaID;
            }

        public void setFechaAsignacion(String fechaAsignacion)
            {
                this.fechaAsignacion = fechaAsignacion;
            }

        public void setFechaFinAsignacion(String fechaFinAsignacion)
            {
                this.fechaFinAsignacion = fechaFinAsignacion;
            }
    }
