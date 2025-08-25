
package m2025.pkg06.bonannonicolas.tp02.programaciónestructurada;


public class Ejercicio12 {
            public static void main(String[] args) {
                         
                double [] precios = {199.99, 299.5, 149.75, 399,89.99};
                
                System.out.println("Precios Originales: ");
                for (double precio : precios) {
                      System.out.println("Precio: $" + precio);                     
                }
                
                System.out.println("\nPrecios Modificados: ");
                precios[2] = 129.99;
               
                for (double precio : precios)  {
                      System.out.println("Precio: $" + precio);                     
                }               
               
    }
}
