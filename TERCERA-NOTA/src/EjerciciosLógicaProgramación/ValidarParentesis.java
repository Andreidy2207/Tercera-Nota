package EjerciciosLógicaProgramación;

import java.util.Scanner;
import java.util.Stack;

public class ValidarParentesis {

    /**
     * Valida si el orden de los paréntesis en el string es válido.
     * - Usa un stack para rastrear '(' y poppear con ')'.
     */

    public static boolean validarParentesis(String str) {
        if (str == null) {
            return false;
        }

        Stack<Character> stack = new Stack<>();
        for (char c : str.toCharArray()) {
            if (c == '(') {
                stack.push(c);
            } else if (c == ')') {
                if (stack.isEmpty()) {
                    return false;  
                }
                stack.pop();
            }
        }

        return stack.isEmpty();  
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Ingresa un string con paréntesis: ");
        String input = scanner.nextLine();
        
        boolean valido = validarParentesis(input);
        
        System.out.println("¿Es válido? " + valido);
        
        scanner.close();
    }
}
