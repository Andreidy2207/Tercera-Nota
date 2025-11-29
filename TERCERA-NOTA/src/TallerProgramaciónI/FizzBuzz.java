package TallerProgramaciónI;

import java.util.Scanner;

public class FizzBuzz {

    /**
     * Imprime Fizz Buzz del 1 al límite dado.
     */
    
    public static void imprimirFizzBuzz(int limite) {
        for (int i = 1; i <= limite; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                System.out.println("fizzbuzz");
            } else if (i % 3 == 0) {
                System.out.println("fizz");
            } else if (i % 5 == 0) {
                System.out.println("buzz");
            } else {
                System.out.println(i);
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Ingresa el límite superior (por defecto 100): ");
        int limite;
        try {
            limite = Integer.parseInt(scanner.nextLine());
            if (limite <= 0) {
                System.out.println("Límite inválido. Usando 100.");
                limite = 100;
            }
        } catch (NumberFormatException e) {
            System.out.println("Entrada inválida. Usando 100.");
            limite = 100;
        }
        
        imprimirFizzBuzz(limite);
        
        scanner.close();
    }
}
