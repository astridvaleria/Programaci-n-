/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package donaciondesangre;

import java.util.Scanner;

/**
 *
 * @author astri
 */
public class DonaciondeSangre {

    /**
     * @param args the command line arguments
     * * Desarrollar un algoritmo que permita determinar si
     * el usuario puede donar sangre o no, basandose en su edad (18 - 65)
     * y peso (Mas de 110 lbs). 
     * Si se llega a cumplir los criterios antes expuestos, solo
     * se podra donar sangre si ha comido.
     * 
     * Otro elemento que se tiene que considerar para poder donar sangre
     * es tener el nivel de hierro/hemoglobina en la sangre en los 
     * niveles adecuados.
     * Para los hombres tiene que ser mas de 14 y las mujeres mas de 12
     * 
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner entrada = new Scanner(System.in);
        
        int edad = 0;
        double peso = 0;
        char comio = 'a';
        int nivel = 0;
        String genero = "x";
        
        System.out.println("Bienvenido al centro de donacion de sangre");
        System.out.println("Porfavor, brindanos los siguientes datos para saber si eres apto: ");
        System.out.print("\nIngresa tu edad (18 - 65): ");
        edad = entrada.nextInt();
        
        System.out.print("Ingresa tu peso(Mas de 110 lbs): ");
        peso = entrada.nextDouble();
        
        if (edad >= 18 && edad <= 65 && peso >= 110) {
            
            entrada.nextLine();
     
            System.out.println("Ya comio?");
            comio = entrada.nextLine().charAt(0);
            
            if (comio == 'S' || comio == 's' ) {
                System.out.println("Si puede donar");
                
            }else{
                System.out.println("Necesita comer!");
            }
            
            
        } else{
            System.out.println("No se puede donar");
        }
        
        System.out.println("\nCuales son sus niveles de hierro");
        nivel = entrada.nextInt();
        
        entrada.nextLine();
        System.out.println("Eres Hombre o Mujer?");
        genero = entrada.nextLine().toUpperCase();
        
        if ((nivel >= 14 && genero.equals("Hombre" ))|| (nivel >= 12 && genero.equals ("Mujer"))) {
            System.out.println("Si se puede donar sangre"); 
        } else {
            System.out.println("No se puede donar");
        }
        
    }//Fin de Main
    
}//Fin de Class
