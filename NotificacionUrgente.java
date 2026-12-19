package com.sistema.notificaciones.abstraccion;

import com.sistema.notificaciones.implementacion.CanalNotificacion;

/** Abstracción refinada: destaca los mensajes que requieren atención inmediata. */
public class NotificacionUrgente extends Notificacion {

    public NotificacionUrgente(CanalNotificacion canal) {
        super(canal);
    }

    @Override
    public void notificar(String destinatario, String mensaje) {
        validarDatos(destinatario, mensaje);
        canal.enviar(destinatario, "[URGENTE] Acción inmediata",
                "ATENCIÓN PRIORITARIA: " + mensaje.toUpperCase());
    }
}
