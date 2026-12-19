package com.sistema.notificaciones.implementacion;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/** Implementador concreto: presenta la notificación en la consola. */
public class CanalConsola implements CanalNotificacion {

    @Override
    public void enviar(String destinatario, String asunto, String cuerpo) {
        String fecha = LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
        System.out.println("--- CANAL: CONSOLA ---");
        System.out.println("Fecha: " + fecha);
        System.out.println("Destinatario: " + destinatario);
        System.out.println("Asunto: " + asunto);
        System.out.println("Mensaje: " + cuerpo + "\n");
    }
}
