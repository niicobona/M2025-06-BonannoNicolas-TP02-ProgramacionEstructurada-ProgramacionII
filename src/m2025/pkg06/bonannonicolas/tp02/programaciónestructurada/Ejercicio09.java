
package m2025.pkg06.bonannonicolas.tp02.programaciónestructurada;

import java.util.Scanner;


public class Ejercicio09 {
         public static void main(String[] args) {
         Scanner input = new Scanner (System.in);
         double precioProducto, pesoProducto, costoEnvio, resultado;
         String zonaEnvio;
         
             System.out.println("Ingrese el precio del producto: ");
             precioProducto = Double.parseDouble(input.nextLine());
         
             System.out.println("Ingrese el peso del producto en kg:\n(Si el peso del producto es mayor a 10, se le realizara un recargo de 50 pesos.) ");
             pesoProducto = Double.parseDouble(input.nextLine());
             
             System.out.println("Ingrese la zona de envio (Nacional o Internacional): ");
             zonaEnvio = input.nextLine();
             
             switch (zonaEnvio) {
                 case "Nacional":
                 case "nacional":
                              costoEnvio=20;
                              resultado = calcularCostoDeEnvio ( precioProducto,pesoProducto, costoEnvio);
                              System.out.println("El total a pagar es de: " + resultado);
                     break;
                 case "Internacional":
                 case "internacional":
                            costoEnvio = 50;
                            resultado = calcularCostoDeEnvio ( precioProducto,pesoProducto, costoEnvio);
                            System.out.println("El total a pagar es de: " + resultado);
                      break;
                 default:
                     System.out.println("zona de envio INCORRECTA!!!");
             }
                                         
    }
         static double calcularCostoDeEnvio (double pProducto,double pesoPro, double cEnvio) {
                   double precioTotal;
                   if (pesoPro < 10){
                   precioTotal = pProducto + cEnvio ;
                   } else {
                    precioTotal = pProducto + cEnvio + 50;   
                   }
                   return precioTotal;   
                  
         }

}
