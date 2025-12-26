package BioManageSys.controlador;

import BioManageSys.modelo.Usuario;
import BioManageSys.repository.UsuarioRepositoryImple;
import BioManageSys.repository.UsuarioRepository;
import java.util.List;
import java.util.Optional;

public class UsuarioControlador {
    private UsuarioRepository usuarioRepositorio;

    public UsuarioControlador() {
        this.usuarioRepositorio = new UsuarioRepositoryImple();
    }

    public Usuario autenticar(String username, String password) {
        try {
            List<Usuario> usuarios = usuarioRepositorio.mostrarTodosLosUsuarios();

            if (usuarios == null || usuarios.isEmpty()) {
                if (username.equals("admin") && password.equals("admin123")) {
                    return new Usuario(0, "admin", "admin123", "administrador", null);
                }
            }

            if (usuarios != null) {
                Optional<Usuario> usuarioEncontrado = usuarios.stream()
                        .filter(u -> u.getUsername().equals(username) && u.getPassword().equals(password))
                        .findFirst();

                if (usuarioEncontrado.isPresent()) {
                    return usuarioEncontrado.get();
                }
            }
        } catch (Exception e) {
            System.out.println("advertencia: error conectando con usuarios (" + e.getMessage() + ")");
            if (username.equals("admin") && password.equals("admin123")) {
                return new Usuario(0, "admin", "admin123", "administrador", null);
            }
        }
        return null;
    }
}
