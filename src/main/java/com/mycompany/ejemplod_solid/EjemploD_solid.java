/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejemplod_solid;

import java.util.Scanner;

/**
 *
 * @author USER
 */
public class EjemploD_solid {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Enviar notificacion por Email");
            System.out.println("2. Enviar notificacion por SMS");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = sc.nextInt();

            Notificacion notificador = null;

            switch (opcion) {
                case 1:
                    notificador = new EnviarCorreo();
                    break;

                case 2:
                    notificador = new Enviar();
                    break;

                case 3: break;

                default:
                    System.out.println("Opcion invalida");
            }

            if (notificador != null) {
                NotificacionServicio servicio = new NotificacionServicio(notificador);
                servicio.notificar();
            }

        } while (opcion != 3);

    }
}
