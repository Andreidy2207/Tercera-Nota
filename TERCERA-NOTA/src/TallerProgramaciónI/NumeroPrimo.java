package TallerProgramaciónI;

import java.util.Scanner;

public class NumeroPrimo {

    /**
     * Verifica si un número es primo.
     * - Mayor que 1.
     * - No divisible por ningún número entre 2 y sqrt(n).
     */

    public static boolean esPrimo(int numero) {
        if (numero <= 1) {
            return false;
        }
        if (numero == 2) {
            return true;  
        }
        if (numero % 2 == 0) {
            return false;  
        }

        for (int i = 3; i * i <= numero; i += 2) {
            if (numero % i == 0) {
                return false;
            }
        }
        return true;
    }

    /**
     * Imprime todos los números primos entre 1 y 100.
     */

    public static void imprimirPrimosHasta100() {
        System.out.println("Números primos entre 1 y 100:");
        for (int i = 2; i <= 100; i++) {
            if (esPrimo(i)) {
                System.out.print(i + " ");
            }
        }
        System.out.println(); 
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Ingresa un número entero positivo: ");
        int numero;
        try {
            numero = Integer.parseInt(scanner.nextLine());
            if (numero <= 0) {
                System.out.println("El número debe ser positivo.");
                numero = 7; 
            }
        } catch (NumberFormatException e) {
            System.out.println("Entrada inválida.");
            numero = 7;
        }
        
        boolean esPrimo = esPrimo(numero);
        System.out.println("¿" + numero + " es primo? " + esPrimo);
        
        imprimirPrimosHasta100();
        
        scanner.close();
    }
}

