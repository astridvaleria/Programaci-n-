/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package calculoderectangulo;

import java.util.Scanner;

/**
 *
 * @author astri
 * 
 * Ejercicio 1
 * Calculo con dos variables
 *
 * Desarrollar un programa que solicite la base y la altura de un
 * rectangulo para calcular el area y el perimetro.
 */
public class CalculodeRectangulo {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
         Scanner entrada = new Scanner(System.in);

        // Declaracion de variables
        double base = 0;
        double altura = 0;
        double area = 0;
        double perimetro = 0;

        System.out.println("CALCULO DEL AREA Y PERIMETRO DE UN RECTANGULO");
        System.out.println("---------------------------------------------");

        // Captura de datos
        System.out.print("Ingrese la base del rectangulo: ");
        base = entrada.nextDouble();

        System.out.print("Ingrese la altura del rectangulo: ");
        altura = entrada.nextDouble();

        // Operaciones
        area = base * altura; // Calcula el area
        perimetro = 2 * (base + altura); // Calcula el perimetro

        // Resultados
        System.out.printf("\nEl area del rectangulo es: %.2f", area);
        System.out.printf("\nEl perimetro del rectangulo es: %.2f", perimetro);
        System.out.println("");

    }//Fin de Main
    
}//Fin de Class
