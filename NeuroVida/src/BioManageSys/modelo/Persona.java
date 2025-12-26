package BioManageSys.modelo;
import BioManageSys.modelo.Persona;

public class Persona
{
    private int personaID;
    private Departamento departamento;
    private String nombreCompleto;
    private int carnetIdentidad;
    private String cargo;

    public Persona(int personaID, Departamento departamento, String nombreCompleto, int carnetIdentidad, String cargo)
        {
            this.personaID = personaID;
            this.departamento = departamento;
            this.nombreCompleto = nombreCompleto;
            this.carnetIdentidad = carnetIdentidad;
            this.cargo = cargo;
        }

    public int getPersonaID()
        {
            return personaID;
        }

    public  Departamento getDepartamento()
        {
            return departamento;
        }

    public String getNombreCompleto()
        {
            return nombreCompleto;
        }

    public int getCarnetIdentidad()
        {
            return carnetIdentidad;
        }

    public String getCargo()
        {
            return cargo;
        }

    public void setPersonaID(int personaID)
        {
            this.personaID = personaID;
        }

    public void setDepartamento(Departamento depatamento)
        {
            this.departamento = departamento;
        }

    public void setNombreCompleto(String nombreCompleto)
        {
            this.nombreCompleto = nombreCompleto;
        }

    public void setCarnetIdentidad(int carnetIdentidad)
        {
            this.carnetIdentidad = carnetIdentidad;
        }

    public void setCargo(String cargo)
        {
            this.cargo = cargo;
        }
}
