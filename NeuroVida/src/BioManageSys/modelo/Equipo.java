package BioManageSys.modelo;

import java.time.LocalDate;

public class Equipo
    {
    private int equipoID;
    private String nombreEquipo;
    private float costoCompraUSD;
    private LocalDate fechaCompraEquipo;
    private int vidaUtilEquipo;
    private String estado;
    private Categoria categoria;
    private Departamento departamento;
    private Persona persona;

    public Equipo(int equipoID, Categoria categoria, Departamento departamento, Persona persona, String nombreEquipo,
                  float costoCompraUSD, LocalDate fechaCompraEquipo, int vidaUtilEquipo, String estado)
        {
            this.equipoID = equipoID;
            this.categoria = categoria;
            this.departamento = departamento;
            this.persona = persona;
            this.nombreEquipo = nombreEquipo;
            this.costoCompraUSD = costoCompraUSD;
            this.fechaCompraEquipo = fechaCompraEquipo;
            this.vidaUtilEquipo = vidaUtilEquipo;
        }

        public int getEquipoID()
            {
            return equipoID;
            }

        public Categoria getCategoria()
            {
                return categoria;
            }

        public Departamento getDepartamento()
            {
                return departamento;
            }

        public Persona getPersona()
            {
                return persona;
            }

        public String getNombreEquipo()
            {
                return nombreEquipo;
            }

        public float getCostoCompraUSD()
            {
                return costoCompraUSD;
            }

        public LocalDate getfechaCompraEquipo()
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

        public void setCategoriaID(Categoria categoria)
            {
                this.categoria = categoria;
            }

        public void setDepartamentoID(Departamento departamento)
            {
                this.departamento = departamento;
            }

        public void setPersonaID(Persona persona)
            {
                this.persona = persona;
            }

        public void setNombreEquipo(String nombreEquipo)
            {
                this.nombreEquipo = nombreEquipo;
            }

        public void setCostoCompraUSD(float costoCompraUSD)
            {
                this.costoCompraUSD = costoCompraUSD;
            }
        public void setFechaCompraEquipo(LocalDate fechaCompraEquipo)
            {
                this.fechaCompraEquipo = fechaCompraEquipo;
            }

        public void setVidaUtilEquipo(int  vidaUtilEquipo)
            {
                this.vidaUtilEquipo = vidaUtilEquipo;
            }

        public void setEstado(String estado)
            {
                this.estado = estado;
            }
    }
