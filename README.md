# Bridge: Sistema de Notificaciones

- **Autor:** Eduardo Angel Nicolas Pelcastre
- **Asignatura:** Patrones de Diseño / Ingeniería de Software
- **Patrón evaluado:** Bridge (Puente)
- **Caso de uso:** Combinar notificaciones básica y urgente con canales de consola y correo sin una clase por combinación
- **Fecha:** Diciembre de 2026

## Problema y Caso de Uso

Un sistema de notificaciones debe enviar distintos **tipos** de aviso (básico, urgente) por distintos **canales** (consola, correo). Si cada combinación fuera una clase (`BasicaPorConsola`, `BasicaPorCorreo`, `UrgentePorConsola`, `UrgentePorCorreo`...), cada tipo o canal nuevo multiplicaría las clases.

**Caso de uso implementado:** se separan dos jerarquías que varían de forma independiente: la **abstracción** (`Notificacion` con `NotificacionBasica` y `NotificacionUrgente`) y la **implementación** (`Canal` con `CanalConsola` y `CanalCorreo`). La abstracción mantiene una referencia a `Canal` y delega en ella por composición.

La demostración ejecuta las **4 combinaciones** de forma independiente con solo 4 clases concretas y cambia el canal en tiempo de ejecución. El correo es simulado: no usa red ni credenciales.

## Patrón Aplicado: Bridge

- **Patrón aplicado:** Bridge. Desacopla una abstracción de su implementación para que ambas varíen por separado.
- **Composición, no herencia:** `Notificacion` contiene un `Canal` y delega en él el envío (`canal.enviar(...)`).
- **Dos variantes de abstracción:** `NotificacionBasica` (asunto «Aviso») y `NotificacionUrgente` (asunto «[URGENTE]...» y cuerpo en mayúsculas).
- **Dos implementaciones concretas:** `CanalConsola` y `CanalCorreo` (bandeja de salida simulada).
- **Combinaciones libres:** cualquier abstracción funciona con cualquier canal; el canal incluso puede cambiarse con `cambiarCanal`.

### Roles del patrón

| Rol | Clase |
|---|---|
| Abstracción | `Notificacion` (abstracta) |
| Abstracción refinada 1 | `NotificacionBasica` |
| Abstracción refinada 2 | `NotificacionUrgente` |
| Implementador (interfaz) | `Canal` |
| Implementación concreta 1 | `CanalConsola` |
| Implementación concreta 2 | `CanalCorreo` |

### Ventajas y limitaciones

- **Ventaja:** Evita la explosión de clases (M tipos x N canales).
- **Ventaja:** Se agrega un tipo o un canal sin tocar al otro lado.
- **Ventaja:** Permite cambiar el canal en tiempo de ejecución.
- **Ventaja:** Cada jerarquía se prueba por separado.
- **Limitación:** Más interfaces y clases que una solución directa.
- **Limitación:** Más indirección para quien lee el código.
- **Limitación:** Requiere identificar bien qué dimensiones varían.
- **Limitación:** En un sistema simple puede ser excesivo.

## Roles de Abstracción e Implementación

| Rol | Responsabilidad | En este proyecto |
|---|---|---|
| Abstracción | Define qué se quiere hacer (el tipo de notificación) y delega en la implementación | `Notificacion`, `NotificacionBasica`, `NotificacionUrgente` |
| Implementación | Define cómo se hace físicamente (el canal de salida) | `Canal`, `CanalConsola`, `CanalCorreo` |
| El puente | Referencia por composición de la abstracción a la implementación | Atributo `canal` de `Notificacion` |

## Combinaciones sin una Clase por Pareja

| Enfoque | Clases para 2 tipos x 2 canales | Si se agrega un canal SMS |
|---|---|---|
| Herencia (una clase por combinación) | 4 clases concretas | 6 clases (+2) |
| Bridge | 2 abstracciones + 2 canales = 4 clases (+ 2 bases) | 5 clases (+1: `CanalSms`) |

La ventaja crece con el tamaño: 5 tipos x 4 canales requerirían 20 clases con herencia y solo 9 con Bridge.

## Costo de Añadir esta Separación en un Sistema Simple

- **Más piezas para pocas variaciones:** con un solo tipo de notificación y un solo canal, el puente solo agrega una interfaz y una clase base sin beneficio.
- **Diseño por adelantado:** hay que decidir de antemano cuáles son las dos dimensiones que varían; si se eligen mal, el puente no ayuda.
- **Más indirección:** para seguir un envío hay que leer la abstracción y luego la implementación.
- **Cuándo compensa:** cuando ya hay (o se prevén) varias variantes en ambas dimensiones; en un sistema pequeño bastaría una interfaz sencilla.

## Cumplimiento de los Criterios de Aceptación

| Criterio de aceptación | Dónde se cumple |
|---|---|
| La abstracción mantiene una referencia a la interfaz de implementación y delega por composición | `Notificacion.canal`; prueba `probarDelegacionPorComposicion` |
| Al menos dos variantes de abstracción y dos implementaciones concretas | `NotificacionBasica`/`NotificacionUrgente` y `CanalConsola`/`CanalCorreo` |
| La ejecución demuestra al menos cuatro combinaciones sin una clase por pareja | Paso 1 de `Aplicacion` |
| README: roles y costo de añadir la separación en un sistema simple | Secciones de este documento |

## Estructura de Carpetas del Repositorio

```
Bridge-Notificaciones/
├── docs/
│   ├── uml/
│   │   ├── diagrama_clases.svg
│   │   └── diagrama_secuencia.svg
│   ├── flujo_agentico.md
│   ├── infografia_patron.pdf
│   ├── salida_ejecucion.txt
│   └── salida_pruebas.txt
├── src/
│   ├── main/
│   │   └── java/
│   │       └── mx/
│   │           └── solicitudes/
│   │               ├── Aplicacion.java
│   │               ├── Canal.java
│   │               ├── CanalConsola.java
│   │               ├── CanalCorreo.java
│   │               ├── Notificacion.java
│   │               ├── NotificacionBasica.java
│   │               └── NotificacionUrgente.java
│   └── test/
│       └── java/
│           └── mx/
│               └── solicitudes/
│                   └── PruebasBridge.java
├── .gitignore
├── Documentacion_Bridge-Notificaciones.pdf
├── ejecutar.sh
└── README.md
```

## Requisitos e Instrucciones de Ejecución

- **Requisitos:** Java JDK 17 o superior y una terminal de comandos (bash, zsh, PowerShell o CMD). No se usan librerías externas.
- También puede ejecutarse todo con `./ejecutar.sh` (Linux/macOS/Git Bash).

```
# 1. Crear carpeta de salida y compilar clases principales
mkdir -p salida
javac -encoding UTF-8 -d salida src/main/java/mx/solicitudes/*.java

# 2. Ejecutar la demostración
java -cp salida mx.solicitudes.Aplicacion

# 3. Compilar y ejecutar pruebas
javac -encoding UTF-8 -d salida src/main/java/mx/solicitudes/*.java src/test/java/mx/solicitudes/PruebasBridge.java
java -cp salida mx.solicitudes.PruebasBridge
```

En Windows (PowerShell), si los acentos se ven mal, ejecute `java -Dfile.encoding=UTF-8 -Dstdout.encoding=UTF-8 -cp salida mx.solicitudes.Aplicacion`. La evidencia de una ejecución real está en `docs/salida_ejecucion.txt` y `docs/salida_pruebas.txt`.
