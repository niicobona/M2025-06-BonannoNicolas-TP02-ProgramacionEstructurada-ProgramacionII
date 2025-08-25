
package m2025.pkg06.bonannonicolas.tp02.programaciónestructurada;

import java.util.Scanner;


public class Ejercicio11 {
            final static double DESCESPECIAL = 0.10;
            public static void main(String[] args) {
                Scanner input = new Scanner (System.in);
                double precioProducto, precioFinal;
                System.out.println("Ingrese el precio del Producto que desea comprar: ");
                precioProducto = input.nextDouble();
                System.out.println("El descuento aplicado es de: " + calcularDescuentoEspecial(precioProducto) + " pesos.");
                
                precioFinal = precioProducto - calcularDescuentoEspecial (precioProducto);
                
                System.out.println("El precio final del producto con el descuento es de: " + precioFinal + " pesos.");
                
    }
            static double calcularDescuentoEspecial( double precio) {
                double descuentoAplicado;
                descuentoAplicado = (precio * DESCESPECIAL);
                return descuentoAplicado;
            }
}
