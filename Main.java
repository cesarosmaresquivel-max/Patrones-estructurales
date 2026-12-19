package com.sistema.notificaciones;

import com.sistema.notificaciones.abstraccion.Notificacion;
import com.sistema.notificaciones.abstraccion.NotificacionBasica;
import com.sistema.notificaciones.abstraccion.NotificacionUrgente;
import com.sistema.notificaciones.implementacion.CanalConsola;
import com.sistema.notificaciones.implementacion.CanalCorreo;
import com.sistema.notificaciones.implementacion.CanalNotificacion;

/** Punto de entrada: demuestra las cuatro combinaciones del patrón Bridge. */
public class Main {
    public static void main(String[] args) {
        CanalNotificacion correo = new CanalCorreo();
        CanalNotificacion consola = new CanalConsola();

        System.out.println("=== PATRÓN BRIDGE: SISTEMA DE NOTIFICACIONES ===\n");

        // Las variantes de abstracción se combinan libremente con los canales.
        ejecutar("1. Básica + correo",
                new NotificacionBasica(correo),
                "ana@empresa.com", "El reporte semanal está disponible.");

        ejecutar("2. Básica + consola",
                new NotificacionBasica(consola),
                "operador", "El respaldo terminó correctamente.");

        ejecutar("3. Urgente + correo",
                new NotificacionUrgente(correo),
                "admin@empresa.com", "Uso de CPU superior al 95 por ciento.");

        ejecutar("4. Urgente + consola",
                new NotificacionUrgente(consola),
                "administrador local", "Se perdió la conexión con la base de datos.");

        // Prueba adicional: la misma abstracción cambia de implementación.
        System.out.println("5. Cambio de canal durante la ejecución");
        Notificacion alerta = new NotificacionUrgente(consola);
        alerta.notificar("soporte", "Primera entrega por consola.");
        alerta.cambiarCanal(correo);
        alerta.notificar("soporte@empresa.com", "Segunda entrega por correo.");
    }

    private static void ejecutar(String titulo, Notificacion notificacion,
                                 String destinatario, String mensaje) {
        System.out.println(titulo);
        notificacion.notificar(destinatario, mensaje);
    }
}
