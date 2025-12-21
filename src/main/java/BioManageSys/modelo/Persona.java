package BioManageSys.modelo;

public class Persona
{
    private int personaID;
    private int departamentoID;
    private String nombreCompleto;
    private int carnetIdentidad;
    private String cargo;

    public Persona(int personaID, int departamentoID, String nombreCompleto, int carnetIdentidad, String cargo)
        {
            this.personaID = personaID;
            this.departamentoID = departamentoID;
            this.nombreCompleto = nombreCompleto;
            this.carnetIdentidad = carnetIdentidad;
            this.cargo = cargo;
        }

    public int getPersonaID()
        {
            return personaID;
        }

    public  int getDepartamentoID()
        {
            return departamentoID;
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

    public void setDepartamentoID(int departamentoID)
        {
            this.departamentoID = departamentoID;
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
