# Flujo agéntico: implementación del patrón Bridge

## 1. Objetivo
Construir y comprobar un programa Java ejecutable que desacople los tipos de notificación de los canales de salida mediante el patrón Bridge.

## 2. Entradas
- Enunciado del caso de uso: notificaciones básicas y urgentes enviadas por correo y consola.
- Criterios de aceptación de Bridge.
- Requisitos de entrega: Java, nombres y mensajes en español, README, flujo agéntico, dos diagramas SVG e infografía.

## 3. Pasos del flujo de trabajo
1. **Analizar requisitos:** separar las dos dimensiones que pueden variar: tipo de notificación y canal de salida.
2. **Asignar roles:** `Notificacion` como Abstracción; `NotificacionBasica` y `NotificacionUrgente` como Abstracciones refinadas; `CanalNotificacion` como Implementador; y `CanalCorreo` y `CanalConsola` como Implementadores concretos.
3. **Diseñar la composición:** mantener en `Notificacion` una referencia a la interfaz `CanalNotificacion`, recibida desde el constructor.
4. **Implementar:** crear las clases Java, validar destinatario y mensaje, y delegar el envío al canal.
5. **Demostrar combinaciones:** ejecutar Básica-Correo, Básica-Consola, Urgente-Correo y Urgente-Consola; después cambiar el canal de una misma notificación.
6. **Documentar:** elaborar README, diagramas UML en SVG y conservar la infografía PDF.
7. **Validar:** compilar y ejecutar el proyecto; revisar que el código no contenga una clase por cada combinación.

## 4. Agentes y herramientas utilizadas
- **Asistente de IA:** apoyo para analizar criterios, proponer estructura, revisar código y redactar documentación y diagramas.
- **JDK (`javac` y `java`):** compilación y ejecución del programa.
- **Editor de código:** edición y revisión de los archivos.
- **Git y GitHub:** control de versiones y publicación del repositorio.
- **Generación SVG/PDF:** creación y conservación de los recursos gráficos.

## 5. Archivos generados o revisados
- `src/com/sistema/notificaciones/Main.java`
- `src/com/sistema/notificaciones/abstraccion/Notificacion.java`
- `src/com/sistema/notificaciones/abstraccion/NotificacionBasica.java`
- `src/com/sistema/notificaciones/abstraccion/NotificacionUrgente.java`
- `src/com/sistema/notificaciones/implementacion/CanalNotificacion.java`
- `src/com/sistema/notificaciones/implementacion/CanalCorreo.java`
- `src/com/sistema/notificaciones/implementacion/CanalConsola.java`
- `README.md`
- `docs/flujo_agentico.md`
- `docs/uml/diagrama_clases.svg`
- `docs/uml/diagrama_secuencia.svg`
- `docs/infografia_patron.pdf`

## 6. Validación humana
Lista de comprobación para revisar antes de entregar:
- [ ] `Notificacion` recibe `CanalNotificacion` por constructor y delega el envío.
- [ ] Existen dos abstracciones refinadas y dos implementadores concretos.
- [ ] Se ejecutan las cuatro combinaciones sin clases especializadas por pareja.
- [ ] Se puede cambiar el canal en tiempo de ejecución.
- [ ] Se comprueban destinatario y mensaje vacíos o nulos.
- [ ] Los diagramas están en formato SVG y dentro de `docs/uml/`.
- [ ] La infografía incluye definición, funcionamiento, cuándo usar Bridge, ventajas y limitaciones.
- [ ] El repositorio se compila y ejecuta desde las instrucciones del README.

La validación final debe realizarla el estudiante en su equipo y confirmar la salida real antes de publicar el repositorio.
