package  EjerciciosUnidad1;

import java.util.Scanner;  

public class DescuentosTienda {
    public static void main(String[] args) {
        double precioCamiseta, precioPantalon;
        double descuentoBase, descuentoAdicional;
        double precioCamisetaDescuento, precioPantalonDescuento;
        double precioSegundaCamiseta, totalFinal;

        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa el precio original de la camiseta: $");
        precioCamiseta = scanner.nextDouble();
        
        System.out.print("Ingresa el precio original del pantalón: $");
        precioPantalon = scanner.nextDouble();

        System.out.print("Ingresa el porcentaje de descuento base: ");
        descuentoBase = scanner.nextDouble() / 100;  
        
        System.out.print("Ingresa el porcentaje de descuento adicional para la segunda camiseta: ");
        descuentoAdicional = scanner.nextDouble() / 100;  

        scanner.close();

        precioCamisetaDescuento = precioCamiseta * (1 - descuentoBase);
        precioPantalonDescuento = precioPantalon * (1 - descuentoBase);

        precioSegundaCamiseta = precioCamisetaDescuento * (1 - descuentoAdicional);

        totalFinal = precioPantalonDescuento + precioCamisetaDescuento + precioSegundaCamiseta;

        System.out.println("--- Resultados ---");
        System.out.printf("Precio camiseta con descuento base: ", precioCamisetaDescuento);
        System.out.printf("Precio pantalón con descuento base: ", precioPantalonDescuento);
        System.out.printf("Precio segunda camiseta con descuento adicional: ", precioSegundaCamiseta);
        System.out.printf("Precio total final (pantalón + 2 camisetas): ", totalFinal);

        double totalSinSegunda = precioPantalonDescuento + precioCamisetaDescuento;
        System.out.printf("Precio total sin segunda camiseta: ", totalSinSegunda);
    }
}
