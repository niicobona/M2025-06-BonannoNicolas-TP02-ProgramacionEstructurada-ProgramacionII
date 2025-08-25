
package m2025.pkg06.bonannonicolas.tp02.programaciónestructurada;

import java.util.Scanner;


public class Ejercicio04 {
    
    public static void main(String[] args) {
         Scanner input = new Scanner (System.in);
       
         double precioOriginal, precioFinal, descuento;
         char simbolo;
       
         System.out.println("Ingrese el precio original del producto: ");
         precioOriginal = Double.parseDouble(input.nextLine()); 
         
         System.out.println("Ingrese su tipo de categoria  (A, B o C)");
         simbolo = input.nextLine().charAt(0);
         
         switch (simbolo) {
            case 'a':
            case 'A':
                  System.out.println("Usted a seleccionado la Categoria A. El descuento aplicado sera de 10%");        
                  descuento = 10;
                  precioFinal = (precioOriginal * descuento) /100;
                  System.out.println("El precio final con el descuento es de: " + precioFinal + " pesos.");
                break;
            case 'b':
            case 'B':
                  System.out.println("Usted a seleccionado la Categoria B. El descuento aplicado sera de 15%");  
                  descuento = 15;
                  precioFinal = (precioOriginal * descuento) /100;
                  System.out.println("El precio final con el descuento es de: " + precioFinal + " pesos.");
                break;
            case 'C':
            case 'c':
                  System.out.println("Usted a seleccionado la Categoria C. El descuento aplicado sera de 20%");   
                  descuento = 20;
                  precioFinal = (precioOriginal * descuento) /100;
                  System.out.println("El precio final con el descuento es de: " + precioFinal + " pesos.");
                break;
            default:
                System.out.println("La categoria seleccionada es incorrecta.");
        }
        
        
        
        
             
    }
      
}
