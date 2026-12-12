package mx.solicitudes;

/** IMPLEMENTADOR del puente: define cómo se entrega físicamente un mensaje. */
public interface Canal {
    String nombre();
    void enviar(String destinatario, String asunto, String cuerpo);
}
