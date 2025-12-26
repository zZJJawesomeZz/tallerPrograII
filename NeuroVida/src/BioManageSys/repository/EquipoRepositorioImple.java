package BioManageSys.repository;

import BioManageSys.config.ConexionBaseDatos;
import BioManageSys.modelo.Categoria;
import BioManageSys.modelo.Departamento;
import BioManageSys.modelo.Equipo;
import BioManageSys.modelo.Persona;
import java.util.ArrayList;
import java.util.List;
import java.sql.*;


public class EquipoRepositorioImple implements EquipoRepository
{
    private Connection getConexion()
        {
            return ConexionBaseDatos.getInstancia().getConexion();
        }

    @Override
    public void registrarEquipo(Equipo equipo)
        {
            String sql = "INSERT INTO equipo (\"ID_equipo \", nombre, \"costo_compra_USD\", fecha_compra, vida_util_annos, \"ID_categoria\", \"ID_departamento\", \"ID_persona\", estado) VALUES (?, ?, ?, ?, ?, ?, ?,?,?)";
            try (Connection conexion = getConexion(); PreparedStatement prst = conexion.prepareStatement(sql))
            {
                prst.setInt(1, equipo.getEquipoID());
                prst.setString(2, equipo.getNombreEquipo());
                prst.setFloat(3, equipo.getCostoCompraUSD());
                prst.setDate(4, Date.valueOf(equipo.getfechaCompraEquipo()));
                prst.setInt(5, equipo.getVidaUtilEquipo());
                prst.setInt(6, equipo.getCategoria().getCategoriaID());
                prst.setInt(7, equipo.getDepartamento().getDepartamentoID());
                prst.setInt(8, equipo.getPersona().getPersonaID());
                prst.setString(9, equipo.getEstado());
                prst.executeUpdate();
                ResultSet rs = prst.getGeneratedKeys();
                if (rs.next())
                {
                    equipo.setEquipoID(rs.getInt(1));
                }
            }
            catch (SQLException e)
            {
                throw new RuntimeException("Error al registrar el equipo en la base de datos." + e.getMessage());
            }
        }

    private final String SELECT_BASE =
            "SELECT e.*, c.nombre_categoria, d.nombre_departamento, p.nombre as nombre_persona, p.\"CI\", p.cargo " +
                    "FROM equipo e " +
                    "JOIN categoria c ON e.\"ID_categoria\" = c.\"ID_categoria\" " +
                    "JOIN departamento d ON e.\"ID_departamento\" = d.\"ID_departamento\" " +
                    "JOIN persona p ON e.\"ID_persona\" = p.\"ID_persona\" ";

    @Override
    public Equipo buscarEquipoPorID(int equipoID)
        {
            Equipo equipo = null;
            String sql = SELECT_BASE + " WHERE e.\"ID_equipo \" = ?";
            try (Connection conexion = getConexion(); PreparedStatement prst = conexion.prepareStatement(sql))
                {
                    prst.setInt(1, equipoID);
                    ResultSet rs = prst.executeQuery();
            if (rs.next())
                {
                    equipo = mapearEquipo(rs);
                }
        }
        catch (SQLException e)
            {
                throw new RuntimeException("Error al buscar equipo." + e.getMessage());
            }
        return equipo;
    }

    private Equipo mapearEquipo(ResultSet rs) throws SQLException
        {
            Categoria categoria = new Categoria(rs.getInt("ID_categoria"), rs.getString("nombre"));
            Departamento departamento = new Departamento(rs.getInt("ID_departamento"), rs.getString("nombre"));
            Persona persona = new Persona(rs.getInt("ID_persona"), departamento, rs.getString("nombre_completo"), rs.getInt("CI"), rs.getString("cargo"));

            return new Equipo(rs.getInt("ID_equipo"), categoria, departamento, persona,
                rs.getString("nombre"),
                rs.getFloat("costo_compra_USD"),
                rs.getDate("fecha_compra").toLocalDate(),
                rs.getInt("vida_util_annos"),
                rs.getString("estado"));
        }

    @Override
    public List<Equipo> mostrarTodosLosEquipos()
    {
        List<Equipo> listaEquipos = new ArrayList<>();
        try (Connection conexion = getConexion(); PreparedStatement prst = conexion.prepareStatement(SELECT_BASE))
            {
                ResultSet rs = prst.executeQuery();
                while (rs.next())
                    {
                        listaEquipos.add(mapearEquipo(rs));
                    }
            }
        catch (SQLException e)
            {
                throw new RuntimeException("Error al listar equipos." + e.getMessage());
            }
        return listaEquipos;
    }

    @Override
    public void editarEquipo(Equipo equipo)
        {
            String sql = "UPDATE equipo SET nombre=?, \"costo_compra_USD\"=?, fecha_compra=?, vida_util_annos=?, \"ID_categoria\"=?, \"ID_departamento\"=?, \"ID_persona\"=?, estado=? WHERE \"ID_equipo \"=?";
            try (Connection conexion = getConexion(); PreparedStatement prst = conexion.prepareStatement(sql))
                {
                    prst.setString(1, equipo.getNombreEquipo());
                    prst.setFloat(2, equipo.getCostoCompraUSD());
                    prst.setDate(3, Date.valueOf(equipo.getfechaCompraEquipo()));
                    prst.setInt(4, equipo.getVidaUtilEquipo());
                    prst.setInt(5, equipo.getCategoria().getCategoriaID());
                    prst.setInt(6, equipo.getDepartamento().getDepartamentoID());
                    prst.setInt(7, equipo.getPersona().getPersonaID());
                    prst.setString(8, equipo.getEstado());
                    prst.setInt(9, equipo.getEquipoID());
                    prst.executeUpdate();
                }
            catch (SQLException e)
                {
            throw new RuntimeException("Error al editar equipo" + e.getMessage());
                }
        }
}