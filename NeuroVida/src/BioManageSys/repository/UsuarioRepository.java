package BioManageSys.repository;

import BioManageSys.modelo.Usuario;
import java.util.List;

public interface UsuarioRepository
    {
        void registrarUsuario(Usuario usuario);
        Usuario buscarUsuarioPorID(int  usuarioID);
        List<Usuario> mostrarTodosLosUsuarios();
        void editarUsuario(Usuario usuario);
    }
