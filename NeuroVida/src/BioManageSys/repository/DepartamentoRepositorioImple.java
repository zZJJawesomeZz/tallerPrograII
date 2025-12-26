package BioManageSys.repository;

import BioManageSys.config.ConexionBaseDatos;
import BioManageSys.modelo.Departamento;
import java.util.ArrayList;
import java.util.List;
import java.sql.*;

public class DepartamentoRepositorioImple implements DepartamentoRepository
    {
        private Connection getConexion()
            {
                return ConexionBaseDatos.getInstancia().getConexion();
            }

        @Override
        public void registrarDepartamento(Departamento departamento)
            {
                String sql = "INSERT INTO departamento (\"ID_departamento\", nombre) VALUES (?,?)";
                try(Connection conexion = getConexion(); PreparedStatement prst = conexion.prepareStatement(sql) )
                    {
                        prst.setInt(1, departamento.getDepartamentoID());
                        prst.setString(2, departamento.getNombreDepartamento());
                        prst.executeUpdate();
                    }
                catch (SQLException e)
                    {
                        throw new RuntimeException("Error al registrar departamento" + e.getMessage());
                    }
            }

        @Override
        public Departamento buscarDepartamentoPorID(int departamentoID)
            {
                Departamento departamento = null;
                String sql = "SELECT * FROM departamento WHERE \"ID_departamento\" = ?";
                try(Connection conexion = getConexion(); PreparedStatement prst = conexion.prepareStatement(sql) )
                    {
                        prst.setInt(1, departamentoID);
                        ResultSet rs = prst.executeQuery();
                        if (rs.next())
                            {
                                departamento = mapearDepartamento(rs);
                            }
                    }
                catch(SQLException e)
                    {
                        throw new RuntimeException("Error al buscar departamento" + e.getMessage());
                    }

                return departamento;
            }

        private Departamento mapearDepartamento(ResultSet rs) throws SQLException
            {
                return new Departamento(rs.getInt("ID_departamento"), rs.getString("nombre"));
            }

        @Override
        public List<Departamento> mostrarTodosLosDepartamentos()
            {
                List<Departamento> departamentosLista = new ArrayList<>();
                String sql = "SELECT * FROM departamento";
                try(Connection conexion = getConexion(); PreparedStatement prst = conexion.prepareStatement(sql) )
                    {
                        ResultSet rs = prst.executeQuery();
                        while(rs.next())
                            {
                                departamentosLista.add(mapearDepartamento(rs));
                            }
                    }
                catch(SQLException e)
                    {
                        throw new RuntimeException("Error al mostrar los departamentos" + e.getMessage());
                    }

                return departamentosLista;
            }

        public void editarDepartamento(Departamento departamento)
            {
                String sql = "UPDATE departamento SET nombre = ? WHERE \"ID_departamento\"= ?";
                try(Connection conexion = getConexion(); PreparedStatement prst = conexion.prepareStatement(sql) )
                    {
                        prst.setString(1, departamento.getNombreDepartamento());
                        prst.setInt(2, departamento.getDepartamentoID());
                    }
                catch(SQLException e)
                    {
                        throw new RuntimeException("Error al editar departamento" + e.getMessage());
                    }
            }
    }
