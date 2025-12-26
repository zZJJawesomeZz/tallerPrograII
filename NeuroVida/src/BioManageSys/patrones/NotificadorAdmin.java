package BioManageSys.patrones;

public class NotificadorAdmin implements Observador {
    @Override
    public void notificar(String mensaje) {
        System.out.println("notificando al admin, " + mensaje);
    }
}
