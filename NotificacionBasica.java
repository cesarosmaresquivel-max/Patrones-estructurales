package com.sistema.notificaciones.abstraccion;

import com.sistema.notificaciones.implementacion.CanalNotificacion;

/** Abstracción refinada: representa un aviso informativo normal. */
public class NotificacionBasica extends Notificacion {

    public NotificacionBasica(CanalNotificacion canal) {
        super(canal);
    }

    @Override
    public void notificar(String destinatario, String mensaje) {
        validarDatos(destinatario, mensaje);
        canal.enviar(destinatario, "Aviso informativo", mensaje);
    }
}
