package EjerciciosLógicaProgramación;

import java.util.Scanner;

public class StringString {

    /**
     * Verifica si el primer string termina con el segundo.
     * - Retorna true si str1.endsWith(str2), false en caso contrario.
     * - Maneja nulls retornando false.
     */

    public static boolean endsWith(String str1, String str2) {
        if (str1 == null || str2 == null) {
            return false;
        }
        return str1.endsWith(str2);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Ingresa el primer string: ");
        String str1 = scanner.nextLine();
        
        System.out.print("Ingresa el segundo string: ");
        String str2 = scanner.nextLine();
        
        boolean result = endsWith(str1, str2);
        
        System.out.println("El primer string termina con el segundo: " + result);
        
        scanner.close();
    }
}
