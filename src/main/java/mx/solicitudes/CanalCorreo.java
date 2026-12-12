package mx.solicitudes;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** IMPLEMENTACIÓN CONCRETA 2: correo simulado (no usa red; guarda los mensajes en una bandeja local). */
public class CanalCorreo implements Canal {
    private final List<String> bandejaDeSalida = new ArrayList<>();

    @Override public String nombre() { return "Correo"; }

    @Override
    public void enviar(String destinatario, String asunto, String cuerpo) {
        String correo = "Para: " + destinatario + " | Asunto: " + asunto + " | Cuerpo: " + cuerpo;
        bandejaDeSalida.add(correo);
        System.out.println("  [CORREO] " + correo);
    }

    public List<String> bandejaDeSalida() { return Collections.unmodifiableList(bandejaDeSalida); }
}
