package mx.solicitudes;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

/** Pruebas de comprobación del Bridge (sin dependencias externas). */
public class PruebasBridge {
    /** Canal de prueba: captura lo enviado sin imprimir. */
    static class CanalFalso implements Canal {
        final List<String> recibidos = new ArrayList<>();
        @Override public String nombre() { return "Falso"; }
        @Override public void enviar(String d, String a, String c) { recibidos.add(d + "|" + a + "|" + c); }
    }

    public static void main(String[] args) {
        probarCuatroCombinaciones();
        probarDelegacionPorComposicion();
        probarCambioDeCanal();
        probarCanalNuloRechazado();
        System.out.println("OK: Todas las pruebas de Bridge pasaron correctamente.");
    }

    private static void probarCuatroCombinaciones() {
        List<Function<Canal, Notificacion>> abstracciones =
                List.of(NotificacionBasica::new, NotificacionUrgente::new);
        int combinaciones = 0;
        for (Function<Canal, Notificacion> fabrica : abstracciones) {
            for (int i = 0; i < 2; i++) {
                CanalFalso canal = new CanalFalso();
                fabrica.apply(canal).enviar("x@correo.mx", "hola");
                comprobar(canal.recibidos.size() == 1, "Cada combinación debe entregar un mensaje");
                combinaciones++;
            }
        }
        comprobar(combinaciones == 4, "Se esperaban 4 combinaciones");
    }

    private static void probarDelegacionPorComposicion() {
        CanalFalso c1 = new CanalFalso(), c2 = new CanalFalso();
        new NotificacionBasica(c1).enviar("a", "mensaje");
        new NotificacionUrgente(c2).enviar("a", "mensaje");
        comprobar(c1.recibidos.get(0).equals("a|Aviso|mensaje"), "Formato básico incorrecto");
        comprobar(c2.recibidos.get(0).equals("a|[URGENTE] Atención inmediata|MENSAJE - Responda a la brevedad."),
                "Formato urgente incorrecto");
    }

    private static void probarCambioDeCanal() {
        CanalFalso a = new CanalFalso(), b = new CanalFalso();
        Notificacion n = new NotificacionBasica(a);
        n.enviar("x", "uno");
        n.cambiarCanal(b);
        n.enviar("x", "dos");
        comprobar(a.recibidos.size() == 1 && b.recibidos.size() == 1, "El cambio de canal no surtió efecto");
        comprobar(n.descripcion().equals("NotificacionBasica por Falso"), "Descripción incorrecta");
    }

    private static void probarCanalNuloRechazado() {
        boolean fallo = false;
        try { new NotificacionBasica(null); } catch (IllegalArgumentException e) { fallo = true; }
        comprobar(fallo, "Se aceptó un canal nulo");
    }

    private static void comprobar(boolean condicion, String mensaje) {
        if (!condicion) throw new AssertionError(mensaje);
    }
}
