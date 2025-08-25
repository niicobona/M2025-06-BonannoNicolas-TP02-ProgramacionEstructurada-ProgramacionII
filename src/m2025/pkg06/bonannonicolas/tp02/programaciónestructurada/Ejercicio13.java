
package m2025.pkg06.bonannonicolas.tp02.programaciónestructurada;


public class Ejercicio13 {
            public static void main(String[] args) {
                double [] precios = {199.99, 299.5, 149.75, 399,89.99};
                
                System.out.println("Precios Originales: ");
                recursividadPrecios(precios, 0);
                
                System.out.println("\nPrecios Modificados: ");
                precios[2] = 129.99;
                
                recursividadPrecios(precios, 0);
    }
            static void recursividadPrecios (double [] precios,int  i){
                if (i < precios.length) {
                    System.out.println("Precio: $" + precios[i]);
                    recursividadPrecios (precios, i + 1);
                     }
                }
}
