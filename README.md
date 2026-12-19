# Patrón Bridge: Sistema de notificaciones

## 1. Problema y caso de uso
El sistema debe enviar notificaciones **básicas** y **urgentes** mediante **correo** o **consola**. Si se crea una clase para cada pareja (`NotificacionBasicaCorreo`, `NotificacionUrgenteConsola`, etc.), el número de clases crece cada vez que se agrega un tipo o canal.

La solución combina dos jerarquías independientes mediante composición. El programa demuestra las cuatro combinaciones posibles y permite cambiar el canal durante la ejecución.

## 2. Patrón aplicado: Bridge (Puente)
Bridge separa la abstracción de su implementación para que ambas puedan variar sin depender directamente una de otra.

### Roles del patrón
- **Abstracción — `Notificacion`:** mantiene una referencia a `CanalNotificacion` y delega el envío mediante `canal.enviar(...)`.
- **Abstracciones refinadas — `NotificacionBasica` y `NotificacionUrgente`:** definen el formato y prioridad del mensaje.
- **Implementador — `CanalNotificacion`:** interfaz que declara la operación común `enviar`.
- **Implementadores concretos — `CanalCorreo` y `CanalConsola`:** resuelven cómo se presenta cada mensaje en su canal.

La relación clave es la composición: una notificación contiene un canal a través de la interfaz, no crea directamente una clase concreta para cada combinación.

### Costo de usar Bridge en un sistema simple
La separación añade clases, una interfaz y un nivel de delegación. Para un programa pequeño con un único tipo de notificación y un canal que nunca cambiará, puede ser complejidad innecesaria. Se justifica cuando se espera agregar o combinar variantes de forma independiente.

**Nota:** `CanalCorreo` simula el envío y muestra el resultado en pantalla; no establece una conexión SMTP real.

## 3. Estructura del proyecto
```text
patron-bridge-notificaciones/
├── src/com/sistema/notificaciones/
│   ├── Main.java
│   ├── abstraccion/
│   │   ├── Notificacion.java
│   │   ├── NotificacionBasica.java
│   │   └── NotificacionUrgente.java
│   └── implementacion/
│       ├── CanalNotificacion.java
│       ├── CanalCorreo.java
│       └── CanalConsola.java
├── docs/
│   ├── flujo_agentico.md
│   ├── infografia_patron.pdf
│   └── uml/
│       ├── diagrama_clases.svg
│       └── diagrama_secuencia.svg
└── README.md
```

## 4. Requisitos
- JDK 11 o superior.
- Terminal o IDE (VS Code, IntelliJ IDEA o Eclipse).

## 5. Compilar y ejecutar
Desde la carpeta raíz del proyecto:

**Windows (PowerShell o CMD):**
```bash
javac -encoding UTF-8 -d bin src/com/sistema/notificaciones/implementacion/*.java src/com/sistema/notificaciones/abstraccion/*.java src/com/sistema/notificaciones/Main.java
java -cp bin com.sistema.notificaciones.Main
```

**Linux o macOS:**
```bash
javac -encoding UTF-8 -d bin $(find src -name "*.java")
java -cp bin com.sistema.notificaciones.Main
```

La salida presenta cuatro combinaciones independientes y una prueba adicional de cambio dinámico de canal.
