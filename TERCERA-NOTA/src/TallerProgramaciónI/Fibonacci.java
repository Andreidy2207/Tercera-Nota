package TallerProgramaciónI;

import java.util.Scanner;

public class Fibonacci {

    /**
     * Imprime los primeros n números de la sucesión de Fibonacci.
     */

    public static void imprimirFibonacci(int n) {
        if (n <= 0) {
            System.out.println("No hay números para imprimir.");
            return;
        }

        long a = 0;  
        long b = 1;  

        System.out.print(a);  
        if (n > 1) {
            System.out.print(", " + b);  
        }

        for (int i = 2; i < n; i++) {
            long siguiente = a + b;
            System.out.print(", " + siguiente);
            a = b;
            b = siguiente;
        }
        System.out.println();  
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Ingresa el número de términos de Fibonacci: ");
        int n;
        try {
            n = Integer.parseInt(scanner.nextLine());
            if (n <= 0) {
                System.out.println("Número inválido.");
                n = 50;
            }
        } catch (NumberFormatException e) {
            System.out.println("Entrada inválida.");
            n = 50;
        }
        
        imprimirFibonacci(n);
        
        scanner.close();
    }
}
