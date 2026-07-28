/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package conversiones;

import java.util.Scanner;

/**
 *
 * @author astri
 */
public class Conversiones {

    /**
     * @param args the command line arguments
     * Objetivos
     * 1. Orden Secuencial de las Instrucciones
     * 2. Capturar Datos desde Teclado
     * 3. Operaciones Aritmeticas
     * 
     * Desarrollar un allgoritmo que me permita convertir los siguientes
     * elementos:
     * 1. Pulgadas a Centimetros
     * 2. Kilometros a Millas
     * Grados Farenheit a grados Celsius
     */
    public static void main(String[] args) {
        // TODO code application logic here
       
      Scanner teclado = new Scanner(System.in);
       
      //Declarar variables
      int pulgadas =0;
      double resultadoCM = 0;
      
      double kilometros = 0;
      double millas =0;
      
      double farenheit = 0;
      double celsius = 0;
      
      
      pulgadas = 10; //Los datos van de der a IZQ->
      
      resultadoCM = pulgadas * 2.54;
      System.out.printf("%d pulgadas es igual a %.2f cm", pulgadas, resultadoCM);
      
      pulgadas = 35;
      resultadoCM = pulgadas * 2.54;
      System.out.printf("\n%.2f cm es igual a %d pulgadas",resultadoCM,pulgadas);
      
        System.out.println("");
        System.out.print("Cuantos kilometros hay de TGU - SPS?: ");
        kilometros = teclado.nextDouble();
        millas = kilometros / 1.6;
        System.out.printf("%.2f km es igual a %.2f millas", kilometros,millas);
        
        System.out.println("");
        System.out.print("Ingrese la temperatura en Farenheith: ");
        farenheit = teclado.nextDouble();
        celsius = (farenheit - 32) * 5/9;
        System.out.printf("%.2f grados Farenheit equivale a %.2f grados Celsius", farenheit,celsius);
        
    }// Fin de Main
    
}//Fin de la Class
