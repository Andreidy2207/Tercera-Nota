package InventarioTienda;

import java.util.Scanner; 

public class Inventario {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); 
        
        final double IMPUESTO = 0.10; 
        
        String[] nombres = new String[10]; 
        int[] cantidades = new int[10]; 
        double[] precios = new double[10]; 
        
        String[][] productosPorCategoria = new String[2][5]; 
        
        int numProductos = 0; 
        System.out.println("Bienvenido al Sistema de Inventario de Tienda");
        System.out.print("¿Cuántos productos desea registrar inicialmente? (Debe ser al menos 1): ");
        int productosIniciales = scanner.nextInt();
        scanner.nextLine(); 
        while (productosIniciales < 1) { 
            System.out.print("Número inválido. Ingrese al menos 1: ");
            productosIniciales = scanner.nextInt();
            scanner.nextLine(); 
        }
        
        for (int i = 0; i < productosIniciales && numProductos < 10; i++) { 
            System.out.print("Nombre del producto " + (i + 1) + ": ");
            nombres[i] = scanner.nextLine();
            System.out.print("Cantidad en inventario: ");
            cantidades[i] = scanner.nextInt();
            System.out.print("Precio por unidad: ");
            precios[i] = scanner.nextDouble();
            scanner.nextLine(); 
            numProductos++;
        }

        boolean agregarMas = true;
        while (agregarMas && numProductos < 10) { 
            System.out.print("¿Desea agregar otro producto? (s/n): ");
            String respuesta = scanner.nextLine();
            if (respuesta.equalsIgnoreCase("s")) {
                System.out.print("Nombre del producto: ");
                nombres[numProductos] = scanner.nextLine();
                System.out.print("Cantidad en inventario: ");
                cantidades[numProductos] = scanner.nextInt();
                System.out.print("Precio por unidad: ");
                precios[numProductos] = scanner.nextDouble();
                scanner.nextLine(); // Limpiar buffer
                numProductos++;
            } else {
                agregarMas = false;
            }
        }

        double[] valoresTotales = new double[numProductos]; 
        double totalInventario = 0.0;
        for (int i = 0; i < numProductos; i++) {
            valoresTotales[i] = cantidades[i] * precios[i]; 
            totalInventario += valoresTotales[i]; 
        }
        double totalConImpuesto = totalInventario * (1 + IMPUESTO);

        System.out.print("¿Desea actualizar la cantidad de algún producto? (s/n): ");
        String actualizar = scanner.nextLine();
        if (actualizar.equalsIgnoreCase("s")) {
            System.out.print("Ingrese el nombre del producto a actualizar: ");
            String nombreBuscar = scanner.nextLine();
            boolean encontrado = false;
            for (int i = 0; i < numProductos; i++) { 
                if (nombres[i].equalsIgnoreCase(nombreBuscar)) {
                    System.out.print("Nueva cantidad: ");
                    cantidades[i] = scanner.nextInt();
                    scanner.nextLine(); 
                    valoresTotales[i] = cantidades[i] * precios[i];
                    totalInventario = 0.0;
                    for (int j = 0; j < numProductos; j++) {
                        totalInventario += valoresTotales[j];
                    }
                    totalConImpuesto = totalInventario * (1 + IMPUESTO);
                    encontrado = true;
                    break;
                }
            }
            if (!encontrado) {
                System.out.println("Producto no encontrado.");
            }
        }
        
        System.out.println("\n--- Reporte del Inventario ---");
        for (int i = 0; i < numProductos; i++) {
            System.out.println("Producto: " + nombres[i] + " | Cantidad: " + cantidades[i] + " | Precio: $" + precios[i] + " | Valor Total: $" + valoresTotales[i]);
        }
        System.out.println("Valor total del inventario (sin impuesto): $" + totalInventario);
        System.out.println("Valor total con impuesto (" + (IMPUESTO * 100) + "%): $" + totalConImpuesto);

        productosPorCategoria[0][0] = "Televisor"; 
        productosPorCategoria[0][1] = "Celular";
        productosPorCategoria[1][0] = "Camisa"; 
        productosPorCategoria[1][1] = "Pantalón";
        System.out.println("\n--- Productos por Categoría (Ejemplo) ---");
        System.out.println("Electrónicos: " + productosPorCategoria[0][0] + ", " + productosPorCategoria[0][1]);
        System.out.println("Ropa: " + productosPorCategoria[1][0] + ", " + productosPorCategoria[1][1]);
        
        scanner.close(); 
    }
}