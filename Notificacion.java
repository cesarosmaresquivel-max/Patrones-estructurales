package com.sistema.notificaciones.abstraccion;

import java.util.Objects;
import com.sistema.notificaciones.implementacion.CanalNotificacion;

/**
 * Abstracción Bridge: define el comportamiento general y delega el envío
 * en un canal, sin depender de una implementación concreta.
 */
public abstract class Notificacion {
    protected CanalNotificacion canal;

    protected Notificacion(CanalNotificacion canal) {
        this.canal = Objects.requireNonNull(canal, "El canal no puede ser nulo.");
    }

    /** Permite cambiar el canal sin cambiar el tipo de notificación. */
    public void cambiarCanal(CanalNotificacion nuevoCanal) {
        this.canal = Objects.requireNonNull(nuevoCanal, "El nuevo canal no puede ser nulo.");
    }

    public abstract void notificar(String destinatario, String mensaje);

    protected void validarDatos(String destinatario, String mensaje) {
        if (destinatario == null || destinatario.isBlank()) {
            throw new IllegalArgumentException("El destinatario es obligatorio.");
        }
        if (mensaje == null || mensaje.isBlank()) {
            throw new IllegalArgumentException("El mensaje no puede estar vacío.");
        }
    }
}
