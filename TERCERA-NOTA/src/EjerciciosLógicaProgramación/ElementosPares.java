package EjerciciosLógicaProgramación;

import java.util.*;

public class ElementosPares {

    /**
     * Retorna una nueva lista con solo los elementos que aparecen un número par de veces.
     * - Usa HashMap para contar frecuencias.
     * - Filtra elementos con frecuencia par.
     */
    public static List<String> filterEvenFrequency(List<String> list) {
        if (list == null || list.isEmpty()) {
            return new ArrayList<>();
        }

        Map<String, Integer> frequencyMap = new HashMap<>();
        for (String item : list) {
            frequencyMap.put(item, frequencyMap.getOrDefault(item, 0) + 1);
        }

        List<String> result = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : frequencyMap.entrySet()) {
            if (entry.getValue() % 2 == 0) {
                result.add(entry.getKey());
            }
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Ingresa los elementos separados por comas (e.g., A,B,A,C,C,C,C): ");
        String input = scanner.nextLine();

        List<String> list = new ArrayList<>();
        if (!input.trim().isEmpty()) {
            String[] items = input.split(",");
            for (String item : items) {
                list.add(item.trim());  
            }
        }
        
        List<String> result = filterEvenFrequency(list);
        
        if (result.isEmpty()) {
            System.out.println("Nueva lista: [] (ningún elemento tiene frecuencia par)");
        } else {
            System.out.println("Nueva lista: " + result);
        }
        
        scanner.close();
    }
}
