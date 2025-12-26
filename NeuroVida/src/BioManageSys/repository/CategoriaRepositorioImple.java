package BioManageSys.repository;
import BioManageSys.config.ConexionBaseDatos;
import BioManageSys.modelo.Categoria;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CategoriaRepositorioImple implements CategoriaRepository
    {
        private Connection getConexion()
            {
                return ConexionBaseDatos.getInstancia().getConexion();
            }

        @Override
        public void crearCategoria(Categoria categoria)
            {
                String sql = "INSERT INTO categoria(\"ID_categoria\", nombre) VALUES (?,?)";

                try (Connection conexion = getConexion(); PreparedStatement prst = conexion.prepareStatement(sql))
                    {
                        prst.setInt(1, categoria.getCategoriaID());
                        prst.setString(2, categoria.getNombreCategoria());
                        prst.executeUpdate();
                    }
                catch(SQLException e)
                    {
                        throw new RuntimeException("Error al crear categoría" + e.getMessage());
                    }
            }

        public Categoria buscarCategoriaPorID(int categoriaID)
            {
                Categoria categoria = null;
                String sql = "SELECT * FROM categoria  WHERE \"ID_categoria\" = ?";

                try(Connection conexion = getConexion(); PreparedStatement prst = conexion.prepareStatement(sql))
                    {
                        prst.setInt(1, categoriaID);
                        ResultSet rs = prst.executeQuery();
                        if (rs.next())
                            {
                                categoria = mapearCategoria(rs);
                            }
                    }
                catch(SQLException e)
                    {
                        throw new RuntimeException("Error al buscar categoria." + e.getMessage());
                    }
                return categoria;
            }

        private Categoria mapearCategoria(ResultSet rs) throws SQLException
            {
                return new Categoria(rs.getInt("ID_categoria"), rs.getString("nombre"));
            }

        public List<Categoria> mostrarTodasLasCategorias()
            {
                List<Categoria> categoriasLista = new ArrayList<>();
                String sql = "SELECT * FROM categoria";
                try(Connection conexion = getConexion(); PreparedStatement prst = conexion.prepareStatement(sql))
                    {
                        ResultSet rs = prst.executeQuery();
                        while (rs.next())
                            {
                                categoriasLista.add(mapearCategoria(rs));
                            }
                    }
                catch(SQLException e)
                    {
                        throw new RuntimeException("Error al mostrar todas las categorías." + e.getMessage());
                    }
                return categoriasLista;
            }

        @Override
        public void editarCategoria(Categoria categoria)
            {
                String sql = "UPDATE categoria SET nombre=? WHERE \"ID_categoria\" = ?";
                try(Connection conexion = getConexion(); PreparedStatement prst = conexion.prepareStatement(sql))
                    {
                        prst.setString(1, categoria.getNombreCategoria());
                        prst.setInt(2, categoria.getCategoriaID());
                        prst.executeUpdate();
                    }
                catch(SQLException e)
                    {
                        throw new RuntimeException("Erro al editar categoría." + e.getMessage());
                    }

            }

    }
