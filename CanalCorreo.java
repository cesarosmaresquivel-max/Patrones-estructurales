package com.sistema.notificaciones.implementacion;

/**
 * Implementador concreto: simula el envío por correo.
 * No realiza una conexión SMTP real; muestra el mensaje para la demostración.
 */
public class CanalCorreo implements CanalNotificacion {

    @Override
    public void enviar(String destinatario, String asunto, String cuerpo) {
        System.out.println("--- CANAL: CORREO (SIMULACIÓN) ---");
        System.out.println("Para: " + destinatario);
        System.out.println("Asunto: " + asunto);
        System.out.println("Mensaje: " + cuerpo);
        System.out.println("Estado: correo simulado correctamente.\n");
    }
}
