/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejemplod_solid;

/**
 *
 * @author USER
 */
public class NotificacionServicio {
    private Notificacion notificador;

    public NotificacionServicio(Notificacion notificador) {
        this.notificador = notificador;
    }

    public void notificar() {
        notificador.enviar("Mensaje enviado correctamente");
    }
}
