package EjerciciosLógicaProgramación;

import java.text.Normalizer;
import java.util.HashSet;

public class Isograma {

    /**
     * Verifica si un string es un isograma.
     * - String vacío: true
     * - Contiene espacios: false (más de una palabra)
     * - Case insensitive, ignora acentos, filtra solo letras y verifica unicidad.
     */
    
    public static boolean isIsogram(String str) {
        
        if (str == null || str.isEmpty()) {
            return true;
        }

        if (str.contains(" ")) {
            return false;
        }

        String cleaned = str.toLowerCase();

        cleaned = Normalizer.normalize(cleaned, Normalizer.Form.NFD);
        cleaned = cleaned.replaceAll("\\p{M}", "");  
        cleaned = cleaned.replaceAll("[^a-z]", "");

        HashSet<Character> uniqueChars = new HashSet<>();
        for (char c : cleaned.toCharArray()) {
            if (!uniqueChars.add(c)) {
                return false;  
            }
        }

        return true;  
    }

   public static void main(String[] args) {
        System.out.println(isIsogram(""));  // true (vacío)
        System.out.println(isIsogram("Hola"));  // true (sin repeticiones)
        System.out.println(isIsogram("Hola mundo"));  // false (espacios)
        System.out.println(isIsogram("Murciélago"));  // true (ignora acentos: m,u,r,c,i,e,l,a,g,o)
        System.out.println(isIsogram("AABB"));  // false (repeticiones)
        System.out.println(isIsogram("Café"));  // true (ignora acento: c,a,f,e)
        System.out.println(isIsogram("123"));  // true (después de clean up, vacío, pero no vacío original)
        System.out.println(isIsogram("A!B@C#"));  // true (después de clean up: a,b,c)
   }
}
