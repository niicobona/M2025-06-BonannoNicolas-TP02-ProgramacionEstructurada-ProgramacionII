
package m2025.pkg06.bonannonicolas.tp02.programaciónestructurada;

import java.util.Scanner;


public class Ejercicio07 {
    
        public static void main(String[] args) {
         Scanner input = new Scanner (System.in);
         int nota;
            do {
                  
                  System.out.println("Ingrese su nota  ( 0 a 10): ");
                  nota = input.nextInt();
                  if (nota < 0 || nota > 10) {
                        System.out.println("ERROR!!! Por favor ingrese una nota valida.");
                  }
            } while (nota < 0 || nota > 10);
            System.out.println("Nota guardada correctamente.");
    }       
}
