package  EjerciciosUnidad1;

import java.util.Scanner;  

public class OperacionesAritmeticas {
    public static void main(String[] args) {
        double numero1, numero2;
        
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Ingresa el primer número: ");
        numero1 = scanner.nextDouble();
        
        System.out.print("Ingresa el segundo número: ");
        numero2 = scanner.nextDouble();
        
        scanner.close();
        
        System.out.println("\nResultados de las operaciones:");
        
        double suma = numero1 + numero2;
        System.out.println("Suma: " + numero1 + " + " + numero2 + " = " + suma);
        
        double resta = numero1 - numero2;
        System.out.println("Resta: " + numero1 + " - " + numero2 + " = " + resta);
        
        double multiplicacion = numero1 * numero2;
        System.out.println("Multiplicación: " + numero1 + " * " + numero2 + " = " + multiplicacion);
        
        if (numero2 != 0) {
            double division = numero1 / numero2;
            System.out.println("División: " + numero1 + " / " + numero2 + " = " + division);
        } else {
            System.out.println("División: No se puede dividir por cero.");
        }
        
        if (numero2 != 0) {
            double modulo = numero1 % numero2;
            System.out.println("Módulo: " + numero1 + " % " + numero2 + " = " + modulo);
        } else {
            System.out.println("Módulo: No se puede calcular el módulo con divisor cero.");
        }
    }
}
