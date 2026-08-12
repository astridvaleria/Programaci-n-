/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package descuentosentiendadesoftware;

import java.util.Scanner;

/**
 *
 * @author astri
 * 
 * Ejercicio 2
 * Clasificacion de Descuentos en Tienda de Software
 *
 * Desarrollar un algoritmo que permita determinar el porcentaje
 * de descuento que recibe un cliente dependiendo de su edad
 * y si posee una membresia premium.
 */
public class DescuentosenTiendadeSoftware {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner entrada = new Scanner(System.in);
        
        int edad = 0;
        char membresia = 'x';
        double precio = 0;
        double descuento = 0;
        double totalDescuento;
        double TOTAL = 0;
        
        System.out.print("Ingresa tu edad: ");
        edad = entrada.nextInt();
        
        System.out.print("Ingrese el precio del juego: ");
        precio = entrada.nextDouble();
        
        //Verificar si es mayor de edad
        if (edad >= 18) {
            
            //Verificar si es mayor a 65 0 verificar si tiene
            //membresia
            if (edad > 65 || membresia == 'S') {
                
                descuento = 20;
                
            } else {
                
                descuento = 10;
            }//Fin if/else descuento para mayores de edad
         
            
        //Verificar si  es menor de edad, si tiene membresia y
        //tiene mas de 12 anios
        } else {
            
            if (membresia == 'S' && edad > 12) {
                
                descuento = 15;
                
            } else {
                
                descuento = 0;
            }//Fin de if/else descuento para menor de edad
            
        }//Fin de if/else de edad
        
        
        //Calculo del descuento
        totalDescuento = (precio * descuento) / 100;
        
        //Calculo del nuevo total que se debe pagar
        TOTAL = precio - totalDescuento;
        
        //Impresion de los resultados
        System.out.printf("\nPrecio original: %.2f",precio);
        System.out.printf("\nDescuento: %.2f",descuento);
        System.out.printf("\nTotal del descuento: %.2f",totalDescuento);
        System.out.printf("\nTotal a pagar: %.2f\n",TOTAL);
                
        
        
    }//Fin de Main
    
}//Fin de class
