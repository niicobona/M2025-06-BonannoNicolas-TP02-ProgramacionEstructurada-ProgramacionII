
package m2025.pkg06.bonannonicolas.tp02.programaciónestructurada;

import java.util.Scanner;


public class Ejercicio10 {
            public static void main(String[] args) {
                Scanner input = new Scanner (System.in);
                int stockActual, cantidadVendida, cantidadRecibida,nuevoStock;
                
                System.out.println("Ingrese el stock actual de Tornillos: ");
                stockActual = Integer.parseInt(input.nextLine());
                
                System.out.println("Ingrese la cantidad de Tornillos  esta semana: ");
                cantidadVendida = Integer.parseInt(input.nextLine());
                
                System.out.println("Ingrese la cantidad de Tornillos recibidos por el  proveedor esta semana: ");
                cantidadRecibida = Integer.parseInt(input.nextLine());
                
                nuevoStock = actualizarStock (stockActual, cantidadVendida, cantidadRecibida);
                System.out.println("El stock actualizado  de Tornillos en la Ferreteria es de: " + nuevoStock + " Tornillos.");
                
    }
            static int actualizarStock (int sActual, int cantVendida,int cantRecibida){
                  int newStock;
                  newStock = sActual - cantVendida + cantRecibida;
                  return newStock;
            }
}
