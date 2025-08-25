
package m2025.pkg06.bonannonicolas.tp02.programaciónestructurada;

import java.util.Scanner;


public class Ejercicio01 {
    
    public static void main(String[] args) {
        
         Scanner input = new Scanner (System.in);
          int anio;
         System.out.println("Ingrese un año para ver si es bisiesto o no: ");
         anio = Integer.parseInt(input.nextLine());
        
         if ((anio % 4 == 0 && anio % 100 != 0) || (anio % 400 == 0)) {
                  System.out.println(anio + " es año  bisiesto.");
         } else {
                  System.out.println(anio + " no es año bisiesto.");
        }
    }
}


