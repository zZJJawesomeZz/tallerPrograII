package BioManageSys.modelo;

public class Equipo
    {
    private int equipoID;
    private int categoriaID;
    private int departamentoID;
    private int personaID;
    private String nombreEquipo;
    private float costoCompraUSD;
    private String fechaCompraEquipo;
    private int vidaUtilEquipo;
    private String estado;

    public Equipo(int equipoID, int categoriaID, int departamentoID, int personaID, String nombreEquipo, float costoCompraUSD, String fechaCompraEquipo, int vidaUtilEquipo, String estado)
        {
            this.equipoID = equipoID;
            this.categoriaID = categoriaID;
            this.departamentoID = departamentoID;
            this.personaID = personaID;
            this.nombreEquipo = nombreEquipo;
            this.costoCompraUSD = costoCompraUSD;
            this.fechaCompraEquipo = fechaCompraEquipo;
            this.vidaUtilEquipo = vidaUtilEquipo;
        }

        public int getEquipoID()
            {
            return equipoID;
            }

        public int getCategoriaID()
            {
                return categoriaID;
            }

        public int getDepartamentoID()
            {
                return departamentoID;
            }

        public int getPersonaID()
            {
                return personaID;
            }

        public String getNombreEquipo()
            {
                return nombreEquipo;
            }

        public float getCostoCompraUSD()
            {
                return costoCompraUSD;
            }

        public String fechaCompraEquipo()
            {
                return fechaCompraEquipo;
            }

        public int getVidaUtilEquipo()
            {
                return vidaUtilEquipo;
            }

        public String getEstado()
            {
                return estado;
            }

        public void setEquipoID(int equipoID)
            {
                this.equipoID = equipoID;
            }

        public void setCategoriaID(int categoriaID)
            {
                this.categoriaID = categoriaID;
            }

        public void setDepartamentoID(int departamentoID)
            {
                this.departamentoID = departamentoID;
            }

        public void setPersonaID(int personaID)
            {
                this.personaID = personaID;
            }

        public void setNombreEquipo(String nombreEquipo)
            {
                this.nombreEquipo = nombreEquipo;
            }

        public void setCostoCompraUSD(float costoCompraUSD)
            {
                this.costoCompraUSD = costoCompraUSD;
            }
        public void setFechaCompraEquipo(String fechaCompraEquipo)
            {
                this.fechaCompraEquipo = fechaCompraEquipo;
            }

        public void setVidaUtilEquipo(int  vidaUtilEquipo)
            {
                this.vidaUtilEquipo = vidaUtilEquipo;
            }

        public void  setEstado(String estado)
            {
                this.estado = estado;
            }
    }
