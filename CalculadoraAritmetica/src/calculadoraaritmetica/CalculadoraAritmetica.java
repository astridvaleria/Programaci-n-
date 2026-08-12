/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package calculadoraaritmetica;

import java.util.Scanner;

/**
 *
 * @author astri
 */
public class CalculadoraAritmetica {

    /**
     * @param args the command line arguments
     * 
     * Ejercicio 3
     * Calculadora Aritmetica de Consola
     *
     * Desarrollar un algoritmo que permita realizar operaciones
     * aritmeticas utilizando dos numeros enteros y un operador.
     *
     * Operaciones:
     * + Suma
     * - Resta
     * / Division
     * * Multiplicacion
     * % Modulo
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner entrada = new Scanner(System.in);
        
        int n1 = 0;
        int n2 = 0;
        char operador = 'a';
        double resultado = 0;
        
        
        System.out.print("Ingrese el primer numero: ");
        n1 = entrada.nextInt();
        
        System.out.print("Ingrese el segundo numero: ");
        n2 = entrada.nextInt();
        
        
        System.out.print("Ingrese el operador (+, -, /, *, %): ");
        operador = entrada.next().charAt(0);
        
        switch(operador){
        
        //Suma
        case '+':
            resultado = n1 + n2;
            System.out.printf("\nResultado: %.2f\n",resultado);
            
            break;
        
        //Resta
        case '-':
            resultado = n1 - n2;
            System.out.printf("\nResultado: %.2f\n",resultado);
            
            break;
        
        //Division
        case '/':
            
            //Ver que el divisor no sea cero
            if (n2 != 0) {
              resultado = (double) n1 / n2;
              System.out.printf("\nResultado: %.2f\n",resultado);  
                
            } else {
                System.out.println("No se puede dividir entre cero");
            }//Fin de if/else de division
            
            break;
         
        //Multiplicacion
        case '*':
              resultado =  n1 * n2;
              System.out.printf("\nResultado: %.2f",resultado);  
              
              break;
        
        //Modulo
        case '%':
            
            //Ver que el divisor no sea cero
            if (n2 != 0) {
              resultado =  n1 % n2;
              System.out.printf("\nResultado: %.2f",resultado);  
                
            } else {
                
                System.out.println("No se puede calcular un modulo con cero");
                
            }//Fin de if/else de modulo
            
            break;
            
        default:
            System.out.println("\nOperador no reconocido");
                    
              break;   
        
    }//Fin de Switch
        
  }//Fin de Main
    
}//Fin de Class
