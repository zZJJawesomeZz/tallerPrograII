package BioManageSys.vista;

import BioManageSys.controlador.UsuarioControlador;
import BioManageSys.modelo.Usuario;
import java.util.Scanner;

public class LoginVista {
    private Scanner scanner;
    private UsuarioControlador controlador;

    public LoginVista() {
        this.scanner = new Scanner(System.in);
        this.controlador = new UsuarioControlador();
    }

    public Usuario iniciarSesion() {
        System.out.println("\n=== bienvenido a biomanage sys ===");
        System.out.println("por favor inicie sesion");

        int intentos = 3;
        while (intentos > 0) {
            System.out.print("usuario: ");
            String user = scanner.nextLine();

            System.out.print("contrasenna: ");
            String pass = scanner.nextLine();

            Usuario usuarioIngresado = controlador.autenticar(user, pass);

            if (usuarioIngresado != null) {
                System.out.println("acceso concedido, bienvenido " + usuarioIngresado.getUsername());
                return usuarioIngresado;
            } else {
                intentos--;
                System.out.println("credenciales incorrectas, intentos restantes: " + intentos);
            }
        }

        System.out.println("demasiados intentos fallidos, cerrando sistema,");
        return null;
    }
}
