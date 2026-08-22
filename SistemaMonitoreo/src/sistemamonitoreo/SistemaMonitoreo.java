/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sistemamonitoreo;

import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author astri
 */
public class SistemaMonitoreo {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner sc = new Scanner(System.in);
        Random rd = new Random();
        
        String nombreUsuario = "John Doe";
        int numLectura = 0;
        int ciclo = 0;
        double tempC = 0;
        double tempF = 0;
        int numSobreCalentamiento = 0;
        double acumTEMP = 0;
        double promedio;
        
        System.out.print("Nombre de Operacion: ");
        nombreUsuario = sc.nextLine().toUpperCase();
        System.out.printf("Validar Captura: %s\n", nombreUsuario);
        
        do{
        System.out.print("Numero de Lecturas: ");
        numLectura = sc.nextInt();
       // System.out.printf("Validar Captura: %d\n", numLectura);
            if (numLectura < 0 || numLectura > 50) {
                System.out.println("VALOR O VALIDO");
                System.out.println("Tiene que ser entre 0 y 50");
                
            }
       
        }while(numLectura < 0 || numLectura > 50);
        
        while(ciclo < numLectura){
            
            tempC = rd.nextDouble(200, 400);
            tempF = (tempC * 9 / 5 ) + 32;
            //System.out.printf("Validacion Random: %.2f\n", tempC);
            System.out.printf("Num Lec: %d\tTemp C: %.2f\n",ciclo+1,tempC);
            System.out.printf("Temp en Faren: %.2f\n",tempF);
            
            if (tempF > 662) {
                
                System.out.println("Alerta!!!...Sobre Calentamiento");
                numSobreCalentamiento++;
            } else {
                
                acumTEMP += tempF;
            }

            ciclo++;
            
        }//Fin de while
        
        promedio = acumTEMP / numLectura;
        
        System.out.println("-------------------------");
        System.out.println("        RESUMEN          ");
        System.out.println("-------------------------");
        System.out.println("");
        System.out.printf("Promedio de TEMP: %.2f\n",promedio);
        System.out.printf("# SobreCalntamiento: %d\n",numSobreCalentamiento);
        
    }//Fin de Main
    
    
}//Fin de Class
