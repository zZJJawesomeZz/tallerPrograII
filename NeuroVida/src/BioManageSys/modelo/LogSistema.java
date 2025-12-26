package BioManageSys.modelo;

import java.time.LocalDate;

public class LogSistema
    {
        private int logSistemaID;
        private int usuarioID;
        private String fechaHoraAccion;
        private String accion;

        public LogSistema(int logSistemaID, int usuarioID, String fechaHoraAccion, String accion)
            {
                this.logSistemaID = logSistemaID;
                this.usuarioID = usuarioID;
                this.fechaHoraAccion = fechaHoraAccion;
                this.accion = accion;
            }

        public int getLogSistemaID()
            {
                return logSistemaID;
            }

        public  int getUsuarioID()
            {
                return usuarioID;
            }

        public String getFechaHoraAccion()
            {
                return fechaHoraAccion;
            }

        public String getAccion()
            {
                return accion;
            }

        public void setLogSistemaID(int logSistemaID)
            {
                this.logSistemaID = logSistemaID;
            }

        public void setUsuarioID(int usuarioID)
            {
                this.usuarioID = usuarioID;
            }

        public void setFechaHoraAccion(String fechaHoraAccion)
            {
                this.fechaHoraAccion = fechaHoraAccion;
            }

        public void setAccion(String accion)
            {
                this.accion = accion;
            }
    }
