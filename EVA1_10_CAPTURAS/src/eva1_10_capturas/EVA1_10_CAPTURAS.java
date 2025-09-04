/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package eva1_10_capturas;

import java.util.Scanner;

/**
 *
 * @author ALEJANDRO JAQUEZ
 */
public class EVA1_10_CAPTURAS {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input =new Scanner (System.in);//CREAMOS EL SCANER
       
        
      
        double FAR,CENT;
        
        
        System.out.println("Introduse tu GRADOD C");
        FAR =input.nextDouble();
        
        CENT=5*(FAR-32)/9;
        
        System.out.println("Nombre capturado es: ");
        System.out.println(CENT);
        
        //COMO CAPTURAR EN JAVVA
       
    }
    
}
