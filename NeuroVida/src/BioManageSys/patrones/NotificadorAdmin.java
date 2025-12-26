package BioManageSys.patrones;

public class NotificadorAdmin implements Observador {
    @Override
    public void notificar(String mensaje) {
        // simulamos el envio de un correo o alerta al admin
        System.out.println("notificando al admin, " + mensaje);
    }
}
