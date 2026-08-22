/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package trayectoriabalistica;

import java.util.Scanner;

/**
 *
 * @author astri
 * 
 * Ejercicio 3
 * Simulacion de trayectoria Balistica
 */
public class TrayectoriaBalistica {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner entrada = new Scanner(System.in);

        double velocidad = 0;
        double angulo = 0;
        double altura = 0;
        double tiempoMaximo = 0;
        double gravedad = 9.8;

        System.out.print("Ingrese la velocidad inicial (m/s): ");
        velocidad = entrada.nextDouble();

        System.out.print("Ingrese el angulo de lanzamiento (1 - 89 grados): ");
        angulo = entrada.nextDouble();

        // Verificar que la velocidad sea mayor que cero
        if (velocidad <= 0) {

            System.out.println("ERROR: La velocidad debe ser mayor a 0");

        } else if (angulo <= 1 || angulo >= 89) {

            System.out.println("ERROR: El angulo debe estar entre 1 y 89 grados");

        } else {

            // Calcular el tiempo aproximado para alcanzar
            // la altura maxima
            tiempoMaximo = (velocidad * Math.sin(Math.toRadians(angulo))) / gravedad;

            System.out.println("\nTRAYECTORIA DEL PROYECTIL");
            System.out.println("-------------------------");

            // Ciclo FOR desde el segundo 1 hasta el segundo 10
            for (int t = 1; t <= 10; t++) {

                // Formula de posicion vertical
                altura = (velocidad * Math.sin(Math.toRadians(angulo)) * t) - (gravedad * Math.pow(t, 2) / 2);

                System.out.printf("Segundo %d - Altura: %.2f metros\n", t, altura);

                // Verificar si alcanzo la altura maxima aproximada
                if (t == Math.round(tiempoMaximo)) {

                    System.out.println("El proyectil alcanza su altura maxima aproximada.");

                } else if (altura < 0) {

                    System.out.println("El proyectil impacto el suelo.");
                    break;

                }//Fin de If/Else

            }//Fin de For

        }//Fin de If/Else de validacion
        
    }//Fin de Main
    
}//Fin de Class
