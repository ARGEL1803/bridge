# Flujo Agéntico de Desarrollo

## Objetivo y Entradas del Flujo

- **Objetivo:** Implementar en Java 17 el patrón Bridge para separar los tipos de notificación de los canales de salida y demostrar cuatro combinaciones.
- **Entradas:** Caso de uso y criterios de aceptación de Bridge; ejemplo de notificaciones básica y urgente con consola y correo.

## Pasos, Agentes, Herramientas y Artefactos Generados

| Paso | Rol / Agente | Herramienta | Archivos generados |
|---|---|---|---|
| 1. Análisis del dominio | Analista | Asistente IA (Claude) | Dos dimensiones que varían de forma independiente: tipo de notificación y canal |
| 2. Diseño | Arquitecto | Asistente IA (Claude) | Abstracción con referencia a `Canal`, dos abstracciones refinadas, dos canales (correo simulado) y canal de prueba para verificar |
| 3. Modelado UML | Modelador UML | Generador SVG | `docs/uml/diagrama_clases.svg`, `docs/uml/diagrama_secuencia.svg` |
| 4. Implementación | Implementador | JDK (javac / java) | 7 archivos en `src/main/java/mx/solicitudes/` |
| 5. Verificación y QA | Agente de Pruebas | JVM | `PruebasBridge.java`, `docs/salida_ejecucion.txt`, `docs/salida_pruebas.txt` |
| 6. Documentación | Documentador | Markdown + Python (PDF) | `README.md`, `docs/flujo_agentico.md`, `docs/infografia_patron.pdf` |

## Validación Humana del Flujo de Trabajo Asistido

- [ ] Compilé con javac en JDK 17+ y ejecuté Aplicacion y PruebasBridge sin errores.
- [ ] Verifiqué las cuatro combinaciones, la delegación por composición, el cambio de canal en ejecución y el rechazo de un canal nulo.
- [ ] Revisé que los UML (solo .svg en docs/uml/) coinciden con el código.
- [ ] Revisé que la infografía cubre definición, funcionamiento, cuándo usarlo, ventajas y limitaciones.
