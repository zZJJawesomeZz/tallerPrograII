package BioManageSys;

import BioManageSys.vista.LoginVista;
import BioManageSys.vista.MenuPrincipal;
import BioManageSys.modelo.Usuario;

public class Main {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            try {
                BioManageSys.vista.gui.MainFrame frame = new BioManageSys.vista.gui.MainFrame();
                frame.setVisible(true);
            } catch (Exception e) {
                System.out.println("error critico iniciando gui: " + e.getMessage());
                e.printStackTrace();
            }
        });
    }
}
