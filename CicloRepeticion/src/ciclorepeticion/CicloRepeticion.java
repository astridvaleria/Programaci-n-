/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ciclorepeticion;

import java.util.Scanner;

/**
 *
 * @author astri
 * 1. Implementar ciclo de repeticion FOR.
 * 2. Uso de CONSTANTES
 */
public class CicloRepeticion {

    /**
     * @param args the command line arguments
     * 
     * se quiere contabilizar la cantidad de minutas que se entregan 
     * a los ninios y ninias en una fiesta. Con ello sacar el porcentaje de 
     * cuantos fueron ninios y ninias.
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
    /*
         Componentes de ciclo de repeticion
        1. Variable de control -> Valor de Iicio
        2. Condcion            -> Limite de repeticion
             Todo ciclo de repeticion se ejecuta y repite
             siempre y cuando la condicion se mantenta VERDADERA.
        3. Modificador de la Variable de Control
    */
    
        for (int i = 0; i < 10; i++) {
            System.out.printf("Valor: %d\n",i);
        }//Fin de ciclo FOR
        
        
        System.out.println("");
        System.out.println("Segundo ciclo FOR");
        
        for (int i = 2; i < 10; i += 2) {
            System.out.printf("Valor: %d\n",i);
        }//Fin de ciclo FOR
        
        Scanner sc = new Scanner (System.in);
        final int TOTAL = 15;
        int numVarones = 0;
        int numMujeres = 0;
        char seleccion = 'a';
        double porcentaje = 0;
        
        for (int i = 0; i < TOTAL; i++) {
            System.out.printf("%d) Quien viene x minuta?\n",i+1);
            System.out.println("V: Varon / M: Mujer");
            System.out.print("Respuesta: ");
            seleccion = sc.next().toUpperCase().charAt(0);
            
            switch(seleccion){
                case 'V':
                    System.out.println("Varon comiendo minuta");
                    numVarones++;
                    break;
                    
                case 'M':
                    System.out.println("Mujer comiendo minuta");
                    numMujeres++;
                        break;
                        
                default:
                    System.out.println("Seleccion no valida");
                    break;
                        
                
            }//Fin de Switch
            
            
        }//Fin de ciclo FOR
        
        System.out.println("\nPorcentaje Varones");
        porcentaje = (double)numVarones / TOTAL;
        System.out.printf("Porcentaje: %.2f\n", porcentaje);
        
        System.out.println("\nPorcentaje de Mujeres");
        porcentaje = (double)numMujeres / TOTAL;
        System.out.printf("Porcentaje: %.2f\n", porcentaje);
        
        
    
    }//Fin de Main
    
}//Fin de Class
