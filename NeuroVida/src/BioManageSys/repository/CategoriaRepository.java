package BioManageSys.repository;
import BioManageSys.modelo.Categoria;
import java.util.List;

public interface CategoriaRepository
    {
        void crearCategoria(Categoria categoria);
        Categoria buscarCategoriaPorID(int categoriaID);
        List<Categoria> mostrarTodasLasCategorias();
        void editarCategoria(Categoria categoria);
    }
