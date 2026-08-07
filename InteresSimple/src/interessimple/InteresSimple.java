/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package interessimple;

import java.util.Scanner;

/**
 *
 * @author astri
 * 
 * Ejercicio 3
 * Interes Simple
 *
 * Desarrollar un programa que calcule el interes simple de un prestamo.
 */
public class InteresSimple {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
         Scanner entrada = new Scanner(System.in);

        // Declaracion de variables
        double capital = 0;
        double interes = 0;
        int tasa = 0;
        int tiempo = 0;

        System.out.println("CALCULO DEL INTERES SIMPLE");
        System.out.println("--------------------------");

        // Captura de datos
        System.out.print("Ingrese el capital inicial: ");
        capital = entrada.nextDouble();

        System.out.print("Ingrese la tasa de interes anual (%): ");
        tasa = entrada.nextInt();

        System.out.print("Ingrese el tiempo en anios: ");
        tiempo = entrada.nextInt();

        // Operacion
        interes = (capital * tasa * tiempo) / 100; //Calculo del interes generado

        // Resultado
        System.out.printf("\nEl interes simple generado es: %.2f", interes);
        System.out.println("");

    }//Fin de Main
    
}//Fin de Class
