package mx.solicitudes;

/** ABSTRACCIÓN REFINADA 2: aviso urgente (cambia asunto y formato del cuerpo). */
public class NotificacionUrgente extends Notificacion {
    public NotificacionUrgente(Canal canal) { super(canal); }

    @Override
    public void enviar(String destinatario, String mensaje) {
        canal.enviar(destinatario, "[URGENTE] Atención inmediata",
                mensaje.toUpperCase() + " - Responda a la brevedad.");
    }
}
