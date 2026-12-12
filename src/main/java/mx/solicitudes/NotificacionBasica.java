package mx.solicitudes;

/** ABSTRACCIÓN REFINADA 1: aviso normal. */
public class NotificacionBasica extends Notificacion {
    public NotificacionBasica(Canal canal) { super(canal); }

    @Override
    public void enviar(String destinatario, String mensaje) {
        canal.enviar(destinatario, "Aviso", mensaje);
    }
}
