package mx.solicitudes;

/** Demostración: 2 tipos x 2 canales = 4 combinaciones con solo 4 clases (no 4 clases por pareja). */
public class Aplicacion {
    public static void main(String[] args) {
        System.out.println("=== Sistema de notificaciones — Demostración Bridge ===");
        Canal consola = new CanalConsola();
        CanalCorreo correo = new CanalCorreo();

        Notificacion[] combinaciones = {
                new NotificacionBasica(consola), new NotificacionBasica(correo),
                new NotificacionUrgente(consola), new NotificacionUrgente(correo)
        };
        System.out.println("\n--- 1. Cuatro combinaciones independientes ---");
        int n = 1;
        for (Notificacion notificacion : combinaciones) {
            System.out.println(n++ + ". " + notificacion.descripcion());
            notificacion.enviar("ana.torres@correo.mx", "Su solicitud S-101 cambió a EN_REVISION");
        }

        System.out.println("\n--- 2. Cambiar el canal en tiempo de ejecución (la abstracción no cambia) ---");
        Notificacion n1 = new NotificacionUrgente(consola);
        n1.enviar("luis.perez@correo.mx", "Falta un documento");
        n1.cambiarCanal(correo);
        System.out.println(n1.descripcion());
        n1.enviar("luis.perez@correo.mx", "Falta un documento");

        System.out.println("\nCorreos en la bandeja simulada: " + correo.bandejaDeSalida().size());
    }
}
