package EjerciciosLógicaProgramación;

import java.text.Normalizer;
import java.util.Scanner;

public class LetrasNumeros {

    /**
     * Reemplaza cada letra de un string por su índice alfabético (A=1, B=2, ..., Z=26).
     * - Realiza clean up: minúsculas, ignora acentos, filtra solo letras (ignora espacios y caracteres especiales).
     * - Retorna un string con números separados por espacios.
     */
    
    public static String replaceWithAlphabetIndex(String str) {

        if (str == null) {
            return "";
        }

        String cleaned = str.toLowerCase();

        cleaned = Normalizer.normalize(cleaned, Normalizer.Form.NFD);
        cleaned = cleaned.replaceAll("\\p{M}", "");  

        cleaned = cleaned.replaceAll("[^a-z]", "");

        StringBuilder result = new StringBuilder();
        for (char c : cleaned.toCharArray()) {
            int index = c - 'a' + 1; 
            if (result.length() > 0) {
                result.append(" ");
            }
            result.append(index);
        }

        return result.toString();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Ingresa una palabra o string: ");
        String input = scanner.nextLine();  
        
        String result = replaceWithAlphabetIndex(input);
        
        if (result.isEmpty()) {
            System.out.println("No hay letras válidas para procesar.");
        } else {
            System.out.println("Números que reemplazan las letras: " + result);
        }
        
        scanner.close();
    }
}
