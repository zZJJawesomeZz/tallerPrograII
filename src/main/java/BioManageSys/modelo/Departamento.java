package BioManageSys.modelo;

public class Departamento
    {
        private int departamentoID;
        private String nombreDepartamento;

        public Departamento (int departamentoID, String nombreDepartamento)
            {
                this.departamentoID = departamentoID;
                this.nombreDepartamento = nombreDepartamento;
            }

        public int getDepartamentoID()
            {
                return departamentoID;
            }

        public String getNombreDepartamento()
            {
                return nombreDepartamento;
            }

        public void setDepartamentoID(int departamentoID)
            {
                this.departamentoID = departamentoID;
            }

        public void setNombreDepartamento(String nombreDepartamento)
            {
                this.nombreDepartamento = nombreDepartamento;
            }


    }
