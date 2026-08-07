/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package areaycircunferenciadecirculo;

import java.util.Scanner;

/**
 *
 * @author astri
 * 
 * Ejercicio 2
 * Uso de la libreria Math
 *
 * Desarrollar un programa que calcule el area y la circunferencia
 * de un circulo utilizando Math.PI y Math.pow().
 */
public class AreayCircunferenciadeCirculo {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
         Scanner entrada = new Scanner(System.in);

        // Declaracion de variables
        double radio = 0;
        double area = 0;
        double circunferencia = 0;

        System.out.println("CALCULO DEL AREA Y CIRCUNFERENCIA");
        System.out.println("--------------------------------");

        // Captura de datos
        System.out.print("Ingrese el radio del circulo: ");
        radio = entrada.nextDouble();

        // Operaciones
        area = Math.PI * Math.pow(radio, 2); //Calculo del area de un circulo
        circunferencia = 2 * Math.PI * radio; //Calculo del perimetro de un circulo

        // Resultados
        System.out.printf("\nEl area del circulo es: %.2f", area);
        System.out.printf("\nLa circunferencia es: %.2f", circunferencia);
        System.out.println("");

    }//Fin de Main
    
}//Fin de Class
