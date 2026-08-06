/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cuentaderestaurante;

import java.util.Scanner;

/**
 *
 * @author astri
 * Objetivo
 * 1. Conocer los diferentes tipos de ciclo repeticion
 * 2. Analizar los componentes de todo ciclo de repeticion.
 * 3. Construir un algoritmo con un ciclo de repeticion
 */
public class CuentadeRestaurante {

    /**
     * Desarrollar un algoritmo que simule la cuenta de un restaurante
     * que se tiene que pagar entre un grupo de amigos (7) dividido
     * en partes iguales.
     * @param args the command line arguments
     */
    
    /*
        Ciclos de Repeticion
        1. While
        2. Do - While
        3. For
        4. Foreach
    
        Componentes de ciclo de repeticion
        1. Variable de control -> Valor de Iicio
        2. Condcion            -> Limite de repeticion
             Todo ciclo de repeticion se ejecuta y repite
             siempre y cuando la condicion se mantenta VERDADERA.
        3. Modificador de la Variable de Control
    */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner sc = new Scanner(System.in);
        double promedioPago = 0;
        int gastoIndividual = 0;
        int gastoAcumulado = 0; //Acumulador
        
        int numPersona = 1; //Variable de control
        
        //Condicion -> Variable de Control con Limite
        while(numPersona <= 7){
            
            //Instrucciones a reetir
            System.out.printf("Persona  %d Cuanto consumiste?: ",numPersona);
            gastoIndividual = sc.nextInt();
            
            gastoAcumulado += gastoIndividual;
            
            
            System.out.printf("P %d\tGasto Ind: %d  \t| Gasto ACUM: %d",
                    numPersona,
                    gastoIndividual,
                    gastoAcumulado);
            System.out.println("");
            System.out.println("");
            
            //Modificador
            //Opcion #1
           // numPersona += 1; //numPersona = numPersona +1;
            
            //Opcion #2
            numPersona++; //Incremento Unitario (POST Incremento)
            
        }//Fin de While
        
        numPersona--;
        System.out.printf("Total Personas: %d",numPersona);
        promedioPago = gastoAcumulado / numPersona;
        
        System.out.printf("\nGasto Promedio x Persona: %.2f\n",promedioPago);
        
        
        
        
    }//Fin de Main
    
}// Fin de Class
