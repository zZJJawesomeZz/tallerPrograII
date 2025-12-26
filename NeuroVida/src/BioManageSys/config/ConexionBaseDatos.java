package BioManageSys.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class ConexionBaseDatos
    {
        private static final String URL = "jdbc:postgresql://localhost:5432/postgres";
        private static final String USER = "postgres";
        private static final String PASSWORD = "123456";
        private Connection conexion;

        // *********************** Singleton para conexión a la base de datos *******
        //instancia privada
        private static ConexionBaseDatos instancia;

        // Constructor privado
        private ConexionBaseDatos()
        {
            try {
                    //Class.forName("org.postgresql.Driver");
                    Properties propiedades = new Properties();
                    propiedades.setProperty("user", USER);
                    propiedades.setProperty("password", PASSWORD);
                    propiedades.setProperty("ssl", "false");

                    this.conexion = DriverManager.getConnection(URL, propiedades);
                    System.out.println("Conexión establecida exitosamente");
                }
            catch (SQLException e)
                {
                    System.err.println("Error al conectar a la base de datos: " + e.getMessage());
                }
        }

        //Metodo de acceso publico
        public static ConexionBaseDatos getInstancia()
            {
                if (instancia == null)
                {
                    instancia = new ConexionBaseDatos();
                }
                return instancia;
            }

        // Generar la conexión
        public Connection getConexion()
        {
            return conexion;
        }

        // Metodo para cerrar la conexion
        public void cerrarConexion() {
            if (conexion != null) {
                try {
                    conexion.close();
                    System.out.println("Conexión cerrada");
                } catch (SQLException e) {
                    System.err.println("Error al cerrar conexión: " + e.getMessage());
                }
            }
        }
    }


