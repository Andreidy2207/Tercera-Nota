package TallerProgramaciónI;

import java.util.Arrays;
import java.util.Scanner;

public class Anagrama {

    /**
     * Verifica si dos palabras son anagramas.
     * - Case insensitive.
     * - No son exactamente iguales.
     */

    public static boolean esAnagrama(String palabra1, String palabra2) {
        if (palabra1 == null || palabra2 == null) {
            return false;
        }

        String p1 = palabra1.toLowerCase();
        String p2 = palabra2.toLowerCase();

        if (p1.equals(p2)) {
            return false;
        }

        if (p1.length() != p2.length()) {
            return false;
        }

        char[] arr1 = p1.toCharArray();
        char[] arr2 = p2.toCharArray();
        Arrays.sort(arr1);
        Arrays.sort(arr2);

        return Arrays.equals(arr1, arr2);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Ingresa la primera palabra: ");
        String palabra1 = scanner.nextLine();
        
        System.out.print("Ingresa la segunda palabra: ");
        String palabra2 = scanner.nextLine();
        
        boolean esAnagrama = esAnagrama(palabra1, palabra2);
        
        System.out.println("¿Son anagramas? " + esAnagrama);
        
        scanner.close();
    }
}
