/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package selecciondevehiculo;

import java.util.Scanner;

/**
 *
 * @author astri
 * Objetivo
 * Estructura de Seleccion
 *  1. Estructura o Formato
 *    a. Palabras Claves -> if else
 *    b. Bloques
 *    c.Terminaciones
 *    d.Condiciones
 *  2. Tipos de Seleccion
 *     a. Simple
 *     b. Doble
 *  3. Condiciones
 *    a.Tipos de Condiciones
 *    b.Tipos de Comparaciones
 */
public class SelecciondeVehiculo {

    /**
     * @param args the command line arguments
     * Desarrollar un algoritmo que me permita determinar los siguientes elementos
     * de un vehiculo
     *  a. Si el tamanio del tanque de combustible agarra mas de 30 litros    (dato numerico)
     *  b.El tipo de combustible si es o no Diesel                            (Dato tipo caracter)
     *  c. Si energeticamente eficiente y ecologico                           (Dato cadena)
     */ 
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner entrada = new Scanner(System.in);
        int cantidadLitros = 0;
        char respuestaTipo = 'a';
        String respuestaCadena = "John Doe";
        
        System.out.println("Me dijeron que eres duenio de un vehiculo \"Verde\"");
        System.out.println("Tienes que echarle biodiesel");
        System.out.print("Cuantos litros te agarra?: ");
        cantidadLitros = entrada.nextInt();
        
        if (cantidadLitros >= 30) {
            System.out.println("Es un vehiculo con grandes capacidades. Seguro la factura es alta!!!");
            
            
        }
        
        System.out.println("");
        entrada.nextLine();
        System.out.println("Tu vehiculo es Diesel Verde? (x = si, y = no");
        respuestaTipo = entrada.nextLine().charAt(0);
        
        if (respuestaTipo == 'x') {
            System.out.println("Si es diesel verde!!. Diesel combinado con ethanol,Se saca del maiz");
            
            
            
        }else{
            System.out.println("Uyyyy.. eres anticimatico.Calentamienti Global!!!");
        }
        
        System.out.println("");
        System.out.print("Tu carro es energeticamente eficiente? :");
        respuestaCadena = entrada.nextLine();
        System.out.printf("Respuesta Ingresada: %s",respuestaCadena);
        
        /*System.out.print("\nSeguro que es asi? :");
        respuestaCadena = entrada.nextLine().toUpperCase();
        System.out.printf("Respuesta Ingresada: %s",respuestaCadena);
        
        System.out.print("\n100% seguro? :");
        respuestaCadena = entrada.nextLine().toLowerCase();
        System.out.printf("Respuesta Ingresada: %s\n",respuestaCadena);
        */
        
        if (respuestaCadena.equals("si")) {
            System.out.println("\nExcelente. Amigable con el ambiente");
            
        } else {
            System.out.println("\nUyy..busca que se puede hacer");
        }
    }//Fin de Main
    
}//Fin de Class
