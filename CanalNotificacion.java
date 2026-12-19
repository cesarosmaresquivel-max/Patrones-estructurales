package com.sistema.notificaciones.implementacion;

/** Implementador: contrato común para los distintos medios de entrega. */
public interface CanalNotificacion {
    void enviar(String destinatario, String asunto, String cuerpo);
}
