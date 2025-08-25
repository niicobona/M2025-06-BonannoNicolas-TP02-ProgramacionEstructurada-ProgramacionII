
package m2025.pkg06.bonannonicolas.tp02.programaciónestructurada;

import java.util.Scanner;

public class Ejercicio02 {
    
     public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
         int num1, num2, num3;
         
         System.out.print("Ingrese 3 numeros enteros:\nPrimer numero:  ");
         num1 = Integer.parseInt(input.nextLine());
         
         System.out.print("Segundo numero: ");
         num2 = Integer.parseInt(input.nextLine());
         
         System.out.print("Tercer numero: ");
         num3 = Integer.parseInt(input.nextLine());
         
         if ((num1 > num2) && (num1 > num3)){
             System.out.println("El mayor es: " + num1);
         } else if ((num2 > num1) && (num2 > num3)) {
             System.out.println("El mayor es: " + num2);
         } else {
             System.out.println("El mayor es: " + num3);
         } 
     }
}
