/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package aprobaciondemateria;

import java.util.Scanner;

/**
 *
 * @author astri
 */
public class AprobaciondeMateria {

    /**
     * @param args the command line arguments
     * 
     * Ejercicio 1 
     * Sistema de Aprobacion de Materia
     * 
     * Desarrollar un programa que solicite a un estudiante:
     * 1. Su nombre
     * 2. 2 notas de dos examenes parciales
     * 
     * Para luego calcular el promedio y determinar si aprobo o
     * reprobo
     * 
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner entrada =new Scanner(System.in);
        
        String nombreEstudiante = "a"; 
        double notaParcial1 = 0; 
        double notaParcial2 = 0;
        double promedioFinal = 0;
        
        System.out.print("Ingrese su nombre: ");
        nombreEstudiante = entrada.nextLine();
        
        System.out.print("Ingrese su 1er nota parcial: ");
        notaParcial1 = entrada.nextDouble();
        
        System.out.print("Ingrese su 2da nota parcial: ");
        notaParcial2 = entrada.nextDouble();
        
        
        promedioFinal = (notaParcial1 + notaParcial2) / 2;
        System.out.printf("Su promedio final es: %.2f", promedioFinal);
        
        if (promedioFinal >= 65.0) {
            System.out.println("\nAPROBADO");  
            
        } else {
            System.out.println("\nREPROBADO");
            
        }//Fin de if/else
        
    }//Fin de Main
    
}//Fin de Class
