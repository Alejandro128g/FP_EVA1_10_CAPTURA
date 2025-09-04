/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package eva1_11_capturas;

import java.util.Scanner;

/**
 *
 * @author ALEJANDRO JAQUEZ
 */
public class EVA1_11_CAPTURAS {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //CALCULO DE VALOCIDAD 
        //SOLICITA DISTANCIAS M Y TIEMPO S
        //CALCULAR LA VELOSIDAD MS
         Scanner input =new Scanner (System.in);//CREAMOS EL SCANER
       
        
      
        double D,V,T;
        
        
        System.out.println("Introduse tu  D");
        D =input.nextDouble();
       
         System.out.println("Introduse tu T");
        T =input.nextDouble();
        
        
        V=D/T;
        
        System.out.println("Tu velocidad es: ");
        System.out.println(V);
        
    }
    
}
