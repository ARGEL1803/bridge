package mx.solicitudes;

/** IMPLEMENTACIÓN CONCRETA 1: escribe el mensaje en la consola. */
public class CanalConsola implements Canal {
    @Override public String nombre() { return "Consola"; }

    @Override
    public void enviar(String destinatario, String asunto, String cuerpo) {
        System.out.println("  [CONSOLA] " + destinatario + " | " + asunto + " | " + cuerpo);
    }
}
