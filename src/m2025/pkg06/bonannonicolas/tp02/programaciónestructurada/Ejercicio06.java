
package m2025.pkg06.bonannonicolas.tp02.programaciónestructurada;

import java.util.Scanner;


public class Ejercicio06 {
    
        public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        int numPos, numNeg, numCero;
        numPos = 0;
        numNeg = 0;
        numCero = 0;
        
            for (int i = 0; i < 10; i++) {
                  int num;
                  System.out.println("Ingrese un numero entero: ");
                  num = input.nextInt();
                  if (num > 0) {
                      numPos ++;
                  } else if  (num < 0){
                      numNeg ++;
                  } else {
                      numCero ++;
                  }
            }
            
            System.out.println("Resultados:\nPositivos: " + numPos + "\nNegativos: " + numNeg + "\nCeros: " + numCero);
    }
    
}
