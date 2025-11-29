package  EjerciciosUnidad1;

import java.util.Scanner;  

public class EvaluacionCondiciones {
    public static void main(String[] args) {
        double numero1, numero2, numero3;
        
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Ingresa el primer número: ");
        numero1 = scanner.nextDouble();
        
        System.out.print("Ingresa el segundo número: ");
        numero2 = scanner.nextDouble();
        
        System.out.print("Ingresa el tercer número: ");
        numero3 = scanner.nextDouble();

        scanner.close();

        if (numero1 > numero2 && numero1 < numero3) {
            System.out.println("El primer número (" + numero1 + ") es mayor que el segundo (" + numero2 + ") y menor que el tercero (" + numero3 + ").");
        } else {
            System.out.println("El primer número (" + numero1 + ") NO cumple con la condición de ser mayor que el segundo (" + numero2 + ") y menor que el tercero (" + numero3 + ").");
        }
    }
}
