/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package conversordeunidadesfisicas;

import java.util.Scanner;

/**
 *
 * @author astri
 */
public class ConversordeUnidadesFisicas {

    /**
     * @param args the command line arguments
     * 
     * Ejercicio 2
     * Conversor de Unidades Fisicas
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
       Scanner entrada = new Scanner(System.in);

        int opcion = 0;
        double magnitud = 0;
        double resultado = 0;

        do {

            System.out.println("\nCONVERSOR DE UNIDADES FISICAS");
            System.out.println("-----------------------------");
            System.out.println("1. Metros a Pies");
            System.out.println("2. Kilogramos a Libras");
            System.out.println("3. Centimetros a Pulgadas");
            System.out.println("4. Salir");

            System.out.print("Seleccione una opcion: ");
            opcion = entrada.nextInt();

            switch (opcion) {

                case 1:

                    // Solicitar la cantidad de metros
                    System.out.print("Ingrese los metros: ");
                    magnitud = entrada.nextDouble();

                    // Verificar que no sea negativa
                    if (magnitud < 0) {

                        System.out.println("ERROR: La cantidad no puede ser negativa");

                    } else {

                        // Convertir metros a pies
                        resultado = magnitud * 3.28084;

                        System.out.printf("%.2f metros son %.2f pies\n", magnitud, resultado);

                    }//Fin de If/Else

                    break;

                case 2:

                    // Solicitar la cantidad de kilogramos
                    System.out.print("Ingrese los kilogramos: ");
                    magnitud = entrada.nextDouble();

                    // Verificar que no sea negativa
                    if (magnitud < 0) {

                        System.out.println("ERROR: La cantidad no puede ser negativa");

                    } else {

                        // Convertir kilogramos a libras
                        resultado = magnitud * 2.20462;

                        System.out.printf("%.2f kilogramos son %.2f libras\n", magnitud, resultado);

                    }//Fin de If/Else

                    break;

                case 3:

                    // Solicitar la cantidad de centimetros
                    System.out.print("Ingrese los centimetros: ");
                    magnitud = entrada.nextDouble();

                    // Verificar que no sea negativa
                    if (magnitud < 0) {

                        System.out.println("ERROR: La cantidad no puede ser negativa");

                    } else {

                        // Convertir centimetros a pulgadas
                        resultado = magnitud / 2.54;

                        System.out.printf("%.2f centimetros son %.2f pulgadas\n", magnitud, resultado);

                    }//Fin de If/Else

                    break;

                case 4:

                    System.out.println("Saliendo del conversor...");

                    break;

                default:

                    System.out.println("Opcion no valida");

                    break;

            }//Fin de Switch

        } while (opcion != 4); 
        
    }//Fin de Main
    
}//Fin de Class
