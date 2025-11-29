package EjerciciosLógicaProgramación;

import java.util.*;

public class MoverCeros {

    /**
     * Mueve todos los ceros (0) al final del array, manteniendo el orden de los no-ceros.
     * - Usa un enfoque con dos punteros para eficiencia.
     */
    
    public static Object[] moverCeros(Object[] arr) {
        if (arr == null || arr.length == 0) {
            return new Object[0];
        }

        // Enfoque con dos punteros (sin contador adicional para ceros)
        int j = 0; 
        for (int i = 0; i < arr.length; i++) {
            if (!arr[i].equals(0)) {  
                arr[j++] = arr[i];
            }
        }
        while (j < arr.length) {
            arr[j++] = 0;
        }

        return arr;
    }

    // Bonus: Versión alternativa sin variable de contador (usando swaps y un loop while)
    public static Object[] moverCerosBonus(Object[] arr) {
        if (arr == null || arr.length == 0) {
            return new Object[0];
        }

        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            // Si el elemento izquierdo no es cero, avanzar left
            if (!arr[left].equals(0)) {
                left++;
            } else {
                // Si es cero, swap con el derecho y mover right
                Object temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;
                right--;
            }
        }

        return arr;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Ingresa los elementos separados por comas (e.g., false,1,0,1,2,0,1,3,a): ");
        String input = scanner.nextLine();
        
        // Parsear entrada a Object[]
        Object[] arr = new Object[0];
        if (!input.trim().isEmpty()) {
            String[] items = input.split(",");
            arr = new Object[items.length];
            for (int i = 0; i < items.length; i++) {
                String item = items[i].trim();
                if (item.equals("true")) {
                    arr[i] = true;
                } else if (item.equals("false")) {
                    arr[i] = false;
                } else {
                    try {
                        arr[i] = Integer.parseInt(item); 
                    } catch (NumberFormatException e) {
                        arr[i] = item;  
                    }
                }
            }
        }

        Object[] result = moverCeros(arr);  
        System.out.println("Array resultante: " + Arrays.toString(result));
        
        scanner.close();
    }
}
