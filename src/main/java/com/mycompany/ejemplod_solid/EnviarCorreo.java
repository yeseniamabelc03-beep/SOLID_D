/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejemplod_solid;

/**
 *
 * @author USER
 */
public class EnviarCorreo implements Notificacion{
    @Override
    public void enviar(String mensaje) {
        System.out.println("Enviando correo: " + mensaje);
    }
}
