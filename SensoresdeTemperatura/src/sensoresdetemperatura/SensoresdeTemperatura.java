/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sensoresdetemperatura;

import java.util.Scanner;

/**
 *
 * @author astri
 * 
 * Ejercicio 1
 * Analisis de Sensores de Temperatura
 */
public class SensoresdeTemperatura {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
         Scanner entrada = new Scanner(System.in);

        double temperatura = 0;
        double sumaTemperaturas = 0;
        double promedio = 0;
        double temperaturaMayor = 0;
        double temperaturaMenor = 0;
        double diferencia = 0;
        int cantidadTemperaturas = 0;

        System.out.println("ANALISIS DE SENSORES DE TEMPERATURA");
        System.out.println("------------------------------------");
        System.out.println("Ingrese -999 para finalizar");

        System.out.print("\nIngrese una temperatura: ");
        temperatura = entrada.nextDouble();

        // Ciclo para leer las temperaturas
        while (temperatura != -999) {

            // Verificar que la temperatura no sea menor
            // que el cero absoluto
            if (temperatura < -273.15) {

                System.out.println("ERROR: Temperatura no valida");

            } else {

                // Acumular las temperaturas validas
                sumaTemperaturas += temperatura;

                // Contar las temperaturas validas
                cantidadTemperaturas++;

                // Guardar la primera temperatura como mayor y menor
                if (cantidadTemperaturas == 1) {

                    temperaturaMayor = temperatura;
                    temperaturaMenor = temperatura;

                } else {

                    // Verificar si es la temperatura mayor
                    if (temperatura > temperaturaMayor) {
                        temperaturaMayor = temperatura;
                    }

                    // Verificar si es la temperatura menor
                    if (temperatura < temperaturaMenor) {
                        temperaturaMenor = temperatura;
                    }

                }//Fin de If/Else de temperaturas

            }//Fin de If/Else de validacion

            // Solicitar la siguiente temperatura
            System.out.print("Ingrese una temperatura: ");
            temperatura = entrada.nextDouble();

        }//Fin de While

        // Verificar si se ingresaron temperaturas validas
        if (cantidadTemperaturas > 0) {

            // Calcular el promedio
            promedio = sumaTemperaturas / cantidadTemperaturas;

            // Calcular la diferencia entre la mayor y menor
            diferencia = temperaturaMayor - temperaturaMenor;

            // Mostrar resultados
            System.out.println("\n-------------------------");
            System.out.println("        RESUMEN");
            System.out.println("-------------------------");

            System.out.printf("Promedio: %.2f\n", promedio);
            System.out.printf("Temperatura mayor: %.2f\n", temperaturaMayor);
            System.out.printf("Temperatura menor: %.2f\n", temperaturaMenor);
            System.out.printf("Diferencia termica: %.2f\n", diferencia);

        } else {

            System.out.println("\nNo se ingresaron temperaturas validas.");

        }//Fin de If/Else
        
    }//Fin de Main
    
}//Fin de Class
