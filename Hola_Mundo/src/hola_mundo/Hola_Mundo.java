/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package hola_mundo;

/**
 *
 * @author astri
 */
public class Hola_Mundo {

    /**
     * @param args the command line arguments
     */
    
    //Sirve para comentar una sola linea
    /* 
       Pleca Asterisco -> Abrir el bloque coentarioi
       Asterisco Pleca -> Cerrar el bloque comentario
    
       Todo lo de enmedio...es un comentario
    
    */
    public static void main(String[] args) {
        // TODO code application logic here
        /*
           1. Imprimir en pntalla
             a. Salidas
             b. Caracteres de Escape
        
           2. Captura de Datos
        */
        
        System.out.println("Hola..me llamo Astrid");
        System.out.println("Este sera mi 1er");
        System.out.println("PROGRAMAAA!!!!!!");
        
        System.out.print("Vamos camino a");
        System.out.print("la clase de ");
        System.out.print("Progra!!");
        
        //System.out.println("");
        System.out.printf("\n Tu apellido es %s", "Lozano");
        //System.out.println("");
        
        System.out.printf("%s Tu apellido es ", "Lozano\n");
       //System.out.println("");
        
        System.out.printf("Tu apellido %s es\n", "Lozano");
        
        System.out.println("Hola \n este es \n nuevo \n amanecer");
        System.out.println("Hola \t este es \t nuevo \t amanecer");
        
        int edad;          //Tipo entero
        double peso;       //Tipo Decimal
        char inicial;      //Tipo Caracterb -> letras, digitos, simbolos Especiales
        String nombre;     //Tipo Cadena 
        boolean estado;    //Tipo estado -> true(verdadero, false(falso)
        
        edad = 21;
        peso = 60.5;
        inicial = 'D';
        nombre = "Astrid";
        
        System.out.printf("Tengo %d anios \n", edad);
        System.out.printf("Mi peso ideal es %.2f \n", peso);
        System.out.printf("Dime %c por mi inicial", inicial);
        System.out.printf("%s es mi nombre", nombre);
    }// Fin de Main
    
}//Fin de Class
