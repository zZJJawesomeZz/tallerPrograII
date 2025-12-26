package BioManageSys.repository;

import BioManageSys.config.ConexionBaseDatos;
import BioManageSys.modelo.Departamento;
import BioManageSys.modelo.Persona;
import BioManageSys.modelo.Usuario;

import java.util.ArrayList;
import java.util.List;
import java.sql.*;

public class UsuarioRepositoryImple implements UsuarioRepository
    {
        private Connection getConexion()
            {
                return ConexionBaseDatos.getInstancia().getConexion();
            }

        @Override
        public void registrarUsuario(Usuario usuario)
            {
                String sql = "INSERT INTO usuario (\"ID_usuario\", username, password, rol, \"ID_persona\") VALUES (?, ?, ?, ?, ?)";
                try (Connection conexion = getConexion(); PreparedStatement prst = conexion.prepareStatement(sql)) {
                    prst.setInt(1, usuario.getUsuarioID());
                    prst.setString(2, usuario.getUsername());
                    prst.setString(3, usuario.getPassword());
                    prst.setString(4, usuario.getRol());
                    prst.setInt(5, usuario.getPersona().getPersonaID());
                    prst.executeUpdate();
                } catch (SQLException e) {
                    throw new RuntimeException("Error al insertar el usuario." + e.getMessage());
                }
            }

        private final String SELECT_BASE =
                "SELECT u.*, p.nombre_completo, p.\"CI\", p.cargo, p.\"ID_departamento\", d.nombre_departamento " +
                        "FROM usuario u " +
                        "JOIN persona p ON u.\"ID_persona\" = p.\"ID_persona\" " +
                        "JOIN departamento d ON p.\"ID_departamento\" = d.\"ID_departamento\"";

        @Override
        public Usuario buscarUsuarioPorID(int usuarioID)
            {
                Usuario usuario = null;
                String sql = SELECT_BASE + " WHERE u.\"ID_usuario\" = ?";
                try (Connection conexion = getConexion(); PreparedStatement prst = conexion.prepareStatement(sql)) {
                    prst.setInt(1, usuarioID);
                    ResultSet rs = prst.executeQuery();
                    if (rs.next()) {
                        usuario = mapearUsuario(rs);
                    }
                } catch (SQLException e) {
                    throw new RuntimeException("Error al buscar el usuario." + e.getMessage());
                }
                return usuario;
            }

        private Usuario mapearUsuario(ResultSet rs) throws SQLException
        {
            Departamento departamento = new Departamento(rs.getInt("ID_departamento"), rs.getString("nombre"));
            Persona persona = new Persona(rs.getInt("ID_persona"), departamento, rs.getString("nombre_completo"), rs.getInt("CI"), rs.getString("cargo"));
            return new Usuario(rs.getInt("ID_usuario"), rs.getString("username"), rs.getString("password"), rs.getString("rol"), persona);
        }

        @Override
        public List<Usuario> mostrarTodosLosUsuarios()
            {
                List<Usuario> usuariosLista = new ArrayList<>();
                String sql = "SELECT * FROM usuario";
                try(Connection conexion = getConexion(); PreparedStatement prst = conexion.prepareStatement(sql))
                {
                    ResultSet rs = prst.executeQuery();
                    while(rs.next())
                    {
                        usuariosLista.add(mapearUsuario(rs));
                    }
                }
                catch (SQLException e)
                {
                    throw new RuntimeException("Error al mostrar la lista de usuarios." + e.getMessage());
                }
                return usuariosLista;
            }

        @Override
        public void editarUsuario(Usuario usuario)
            {
                String sql = "UPDATE usuario SET \"ID_usuario\"=?, username = ?, password=?, rol = ?, \"ID_persona\"= ?";
                try(Connection conexion = getConexion(); PreparedStatement prst = conexion.prepareStatement(sql))
                {
                    prst.setInt(1, usuario.getUsuarioID());
                    prst.setString(2, usuario.getUsername());
                    prst.setString(3, usuario.getPassword());
                    prst.setString(4, usuario.getRol());
                    prst.setInt(5, usuario.getPersona().getPersonaID());
                }
                catch(SQLException e)
                {
                    throw new RuntimeException("Error al editar el usuario." + e.getMessage());
                }
            }
    }
