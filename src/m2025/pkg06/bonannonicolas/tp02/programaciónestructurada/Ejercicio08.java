
package m2025.pkg06.bonannonicolas.tp02.programaciónestructurada;

import java.util.Scanner;


public class Ejercicio08 {
    
            public static void main(String[] args) {
                Scanner input = new Scanner (System.in);
                double impuesto, descuento, precioBase,precioFinal;
                
                System.out.println("Ingrese el precio base del producto: ");
                precioBase = input.nextDouble();
                
                System.out.println("Ingrese el porcentaje de impuesto a aplicar: ");
                impuesto = input.nextDouble();
                
                System.out.println("Ingrese el porcentaje de descuento a aplicar: ");
                descuento = input.nextDouble();
                
                precioFinal = calcularPrecioFinal(impuesto, descuento,precioBase);
                System.out.println("El precio final del producto es de: " +precioFinal + " pesos.");
                               
    }
            static double calcularPrecioFinal (double imp, double desc,double pBase){
                  double pFinal;
                  pFinal = pBase + (pBase * (imp/100)) - (pBase * (desc/100));
                  return pFinal;
            }
}
