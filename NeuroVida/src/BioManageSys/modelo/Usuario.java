package BioManageSys.modelo;
import BioManageSys.modelo.Persona;

public class Usuario
    {
        private int usuarioID;
        private String username;
        private String password;
        private String rol;
        private Persona persona;

        public Usuario(int usuarioID, String username, String password, String rol, Persona persona)
            {
                this.usuarioID = usuarioID;
                this.username = username;
                this.password = password;
                this.rol = rol;
                this.persona = persona;
            }

        public int getUsuarioID()
            {
                return usuarioID;
            }

        public String getUsername()
            {
                return username;
            }

        public String getPassword()
            {
                return password;
            }

        public String getRol()
            {
                return rol;
            }

        public Persona getPersona()
            {
                return persona;
            }

        public void setUsuarioID(int usuarioID)
            {
                this.usuarioID = usuarioID;
            }

        public void setUsername(String username)
            {
                this.username = username;
            }

        public void setPassword(String password)
            {
                this.password = password;
            }

        public void setRol(String rol)
            {
                this.rol = rol;
            }

        public void setPersona(Persona persona)
            {
                this.persona = persona;
            }
    }
