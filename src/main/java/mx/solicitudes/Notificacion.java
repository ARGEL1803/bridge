package mx.solicitudes;

/** ABSTRACCIÓN del puente: define el tipo de notificación y delega la entrega en un Canal (composición). */
public abstract class Notificacion {
    protected Canal canal;

    protected Notificacion(Canal canal) {
        if (canal == null) throw new IllegalArgumentException("Se requiere un canal");
        this.canal = canal;
    }

    public void cambiarCanal(Canal nuevo) {
        if (nuevo == null) throw new IllegalArgumentException("Se requiere un canal");
        this.canal = nuevo;
    }

    public abstract void enviar(String destinatario, String mensaje);

    public String descripcion() { return getClass().getSimpleName() + " por " + canal.nombre(); }
}
