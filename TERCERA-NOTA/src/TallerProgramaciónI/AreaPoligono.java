package TallerProgramaciónI;

import java.util.Scanner;

public class AreaPoligono {

    /**
     * Calcula el área de un polígono dado su tipo y dimensiones.
     * - Triángulo: (base * altura) / 2
     * - Cuadrado: lado * lado
     * - Rectángulo: base * altura
     */
    
    public static double calcularArea(String tipo, double... dimensiones) {
        if (tipo == null || dimensiones == null) {
            return -1;
        }

        String tipoLower = tipo.toLowerCase();

        for (double dim : dimensiones) {
            if (dim <= 0) {
                return -1;
            }
        }

        switch (tipoLower) {
            case "triangulo":
                if (dimensiones.length != 2) {
                    return -1;  
                }
                return (dimensiones[0] * dimensiones[1]) / 2;

            case "cuadrado":
                if (dimensiones.length != 1) {
                    return -1;  
                }
                return dimensiones[0] * dimensiones[0];

            case "rectangulo":
                if (dimensiones.length != 2) {
                    return -1;  
                }
                return dimensiones[0] * dimensiones[1];

            default:
                return -1; 
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Ingresa el tipo de polígono (triangulo, cuadrado, rectangulo): ");
        String tipo = scanner.nextLine();
        
        double[] dimensiones = null;
        
        if ("triangulo".equalsIgnoreCase(tipo) || "rectangulo".equalsIgnoreCase(tipo)) {
            System.out.print("Ingresa la base: ");
            double base = scanner.nextDouble();
            System.out.print("Ingresa la altura: ");
            double altura = scanner.nextDouble();
            dimensiones = new double[]{base, altura};
        } else if ("cuadrado".equalsIgnoreCase(tipo)) {
            System.out.print("Ingresa el lado: ");
            double lado = scanner.nextDouble();
            dimensiones = new double[]{lado};
        } else {
            System.out.println("Tipo de polígono inválido.");
            scanner.close();
            return;
        }
        
        double area = calcularArea(tipo, dimensiones);
        
        if (area == -1) {
            System.out.println("Dimensiones inválidas (deben ser positivas).");
        } else {
            System.out.println("El área del " + tipo + " es: " + area);
        }
        
        scanner.close();
    }
}
