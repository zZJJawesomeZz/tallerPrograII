package BioManageSys.repository;

import BioManageSys.config.ConexionBaseDatos;
import BioManageSys.modelo.Departamento;
import BioManageSys.modelo.Persona;
import java.util.ArrayList;
import java.util.List;
import java.sql.*;

public class PersonaRepositoryImple implements PersonaRepository {
    private Connection getConexion() {
        return ConexionBaseDatos.getInstancia().getConexion();
    }

    @Override
    public void registrarPersona(Persona persona) {
        String sql = "INSERT INTO persona (\"ID_persona\", nombre_completo, \"CI\", cargo, \"ID_departamento\") VALUES (?, ?, ?, ?)";
        try (Connection conexion = getConexion(); PreparedStatement prst = conexion.prepareStatement(sql)) {
            prst.setInt(1, persona.getPersonaID());
            prst.setString(2, persona.getNombreCompleto());
            prst.setInt(3, persona.getCarnetIdentidad());
            prst.setString(4, persona.getCargo());
            prst.setInt(5, persona.getDepartamento().getDepartamentoID());
            prst.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al insertar la persona." + e.getMessage());
        }
    }

    private final String SELECT_BASE =
            "SELECT p.*, d.nombre_departamento " +
                    "FROM persona p " +
                    "JOIN departamento d ON p.\"ID_departamento\" = d.\"ID_departamento\"";

    @Override
    public Persona buscarPersonaPorID(int personaID)
    {
        Persona persona = null;
        String sql = SELECT_BASE + " WHERE p.\"ID_persona\" = ?";
        try (Connection conexion = getConexion(); PreparedStatement prst = conexion.prepareStatement(sql)) {
            prst.setInt(1, personaID);
            ResultSet rs = prst.executeQuery();
            if (rs.next()) {
                persona = mapearPersona(rs);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al buscar la persona." + e.getMessage());
        }

        return persona;
    }

    private Persona mapearPersona(ResultSet rs) throws SQLException
        {
            Departamento departamento = new Departamento(rs.getInt("ID_departamento"), rs.getString("nombre"));
            return new Persona(rs.getInt("ID_persona"), departamento, rs.getString("nombre_completo"), rs.getInt("CI"), rs.getString("cargo"));
        }


        @Override
        public List<Persona> mostrarTodasLasPersonas()
            {
                List<Persona> personasLista = new ArrayList<>();
                String sql = "SELECT * FROM persona";
                try(Connection conexion = getConexion(); PreparedStatement prst = conexion.prepareStatement(sql))
                    {
                        ResultSet rs = prst.executeQuery();
                        while(rs.next())
                            {
                                personasLista.add(mapearPersona(rs));
                            }
                    }
                catch (SQLException e)
                    {
                        throw new RuntimeException("Error al mostrar la lista de personas." + e.getMessage());
                    }
                return personasLista;
            }

        @Override
        public void editarPersona(Persona persona)
            {
                String sql = "UPDATE persona SET \"ID_persona\"=?, nombre_completo = ?, \"CI\"=?, cargo = ?, \"ID_departamento\"= ?";
                try(Connection conexion = getConexion(); PreparedStatement prst = conexion.prepareStatement(sql))
                    {
                        prst.setInt(1, persona.getPersonaID());
                        prst.setString(2, persona.getNombreCompleto());
                        prst.setInt(3, persona.getCarnetIdentidad());
                        prst.setString(4, persona.getCargo());
                        prst.setInt(5, persona.getDepartamento().getDepartamentoID());
                    }
                catch(SQLException e)
                    {
                        throw new RuntimeException("Error al editar la persona." + e.getMessage());
                    }
            }
    }
