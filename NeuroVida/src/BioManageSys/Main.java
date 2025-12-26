package BioManageSys;

import BioManageSys.vista.MenuPrincipal;

public class Main {
    public static void main(String[] args) {
        // iniciamos la aplicacion desde la vista principal
        // manejamos cualquier error fatal aqui
        try {
            System.out.println("iniciando sistema biomanage sys...");
            MenuPrincipal menu = new MenuPrincipal();
            menu.iniciar();
        } catch (Exception e) {
            System.out.println("error fatal en la aplicacion, " + e.getMessage());
        }
    }
}
