
package m2025.pkg06.bonannonicolas.tp02.programaciónestructurada;

import java.util.Scanner;


public class Ejercicio03 {
    
    public static void main(String[] args) {
        
         Scanner input = new Scanner (System.in);
         int edad;
         System.out.println("Ingrese su edad actual: ");
         edad = Integer.parseInt(input.nextLine());
         
         if (edad < 12) {
             System.out.println("Usted es un Niño");
         } else if (( 12 <= edad) && (edad<=17)) {
             System.out.println("Usted es un Adolescente");
         } else if ((18 <= edad ) && (edad <= 59)) {
            System.out.println("Usted es un Adulto");
         } else {
             System.out.println("Usted es un Adulto mayor");
         }
    }    
}
