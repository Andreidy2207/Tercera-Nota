package EjerciciosLógicaProgramación;

import java.util.Scanner;

public class Palindromos {

    /**
     * Verifica si un número puede ser reordenado para formar un palíndromo.
     * - Convierte a string y cuenta frecuencias de dígitos.
     * - Máximo un dígito con frecuencia impar.
     */

    public static boolean puedeFormarPalindromo(long numero) {
        if (numero < 0) {
            return false;  
        }

        String str = String.valueOf(numero);
        int[] frecuencia = new int[10];  

        for (char c : str.toCharArray()) {
            int digito = c - '0';
            frecuencia[digito]++;
        }

        int impares = 0;
        for (int count : frecuencia) {
            if (count % 2 != 0) {
                impares++;
            }
        }

        return impares <= 1;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Ingresa un número positivo: ");
        long numero;
        try {
            numero = Long.parseLong(scanner.nextLine());
            if (numero <= 0) {
                System.out.println("El número debe ser positivo.");
                scanner.close();
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("Entrada inválida. Debe ser un número entero positivo.");
            scanner.close();
            return;
        }
        
        boolean puede = puedeFormarPalindromo(numero);
        
        System.out.println("¿Puede formar un palíndromo? " + puede);
        
        scanner.close();
    }
}
