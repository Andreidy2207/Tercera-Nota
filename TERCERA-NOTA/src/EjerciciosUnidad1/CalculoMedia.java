package  EjerciciosUnidad1;

import java.util.Scanner;  

public class CalculoMedia {
    public static void main(String[] args) {
        double numero1, numero2, numero3, media;

        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa el primer número: ");
        numero1 = scanner.nextDouble();
        
        System.out.print("Ingresa el segundo número: ");
        numero2 = scanner.nextDouble();
        
        System.out.print("Ingresa el tercer número: ");
        numero3 = scanner.nextDouble();

        scanner.close();

        media = (numero1 + numero2 + numero3) / 3;

        System.out.printf("La media de los números ", numero1, numero2, numero3, media);
    }
}
