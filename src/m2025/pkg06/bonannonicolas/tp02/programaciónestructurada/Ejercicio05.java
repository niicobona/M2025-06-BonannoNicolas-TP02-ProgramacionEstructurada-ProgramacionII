
package m2025.pkg06.bonannonicolas.tp02.programaciónestructurada;

import java.util.Scanner;

public class Ejercicio05 {
    
        public static void main(String[] args) {
         Scanner input = new Scanner (System.in);
         int num, suma;
         suma = 0;
          System.out.println("Ingrese un numero (Para acabar el programa ingrese 0):");
          num = Integer.parseInt(input.nextLine());
          
            while ( num != 0) {
                
                  if (num % 2 == 0) {
                      suma += num;
                  }
                  System.out.println("Ingrese un numero (Para acabar el programa ingrese 0): ");
                  num = Integer.parseInt(input.nextLine());
                  
            }
            System.out.println("La suma de todos los numeros pares ingresado es: " + suma);
            
    }
    
}
