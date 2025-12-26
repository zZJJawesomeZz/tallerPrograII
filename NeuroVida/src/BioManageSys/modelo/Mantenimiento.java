package BioManageSys.modelo;

public class Mantenimiento
    {
        private int manteninmientoID;
        private int equipoID;
        private String fechaProgramada;
        private String tipo;
        private String descripcion;
        private float costo;
        private String estado;

        public  Mantenimiento(int manteninmientoID, int equipoID, String fechaProgramada, String tipo, String descripcion, float costo, String estado)
            {
                this.manteninmientoID = manteninmientoID;
                this.equipoID = equipoID;
                this.fechaProgramada = fechaProgramada;
                this.tipo = tipo;
                this.descripcion = descripcion;
                this.costo = costo;
                this.estado = estado;
            }

        public int getManteninmientoID()
            {
                return manteninmientoID;
            }

        public int getEquipoID()
            {
                return equipoID;
            }

        public  String getFechaProgramada()
            {
                return fechaProgramada;
            }

        public  String getTipo()
            {
                return tipo;
            }

        public String  getDescripcion()
            {
                return descripcion;
            }

        public float getCosto()
            {
                return costo;
            }

        public String getEstado()
            {
                return estado;
            }

        public void setManteninmientoID(int manteninmientoID)
            {
                this.manteninmientoID = manteninmientoID;
            }

        public void setEquipoID(int equipoID)
            {
                this.equipoID = equipoID;
            }

        public void setFechaProgramada(String fechaProgramada)
            {
                this.fechaProgramada = fechaProgramada;
            }

        public void setTipo(String tipo)
            {
                this.tipo = tipo;
            }

        public void setDescripcion(String descripcion)
            {
                this.descripcion = descripcion;
            }

        public void setCosto(float costo)
            {
                this.costo = costo;
            }

        public void  setEstado(String estado)
            {
                this.estado = estado;
            }
    }
