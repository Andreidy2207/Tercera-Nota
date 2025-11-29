package  EjerciciosUnidad1;

import java.util.Scanner;  

public class DatosPersonas {
    public static void main(String[] args) {
        String nombre;
        int edad;
        double altura;

        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa tu nombre: ");
        nombre = scanner.nextLine();  

        System.out.print("Ingresa tu edad: ");
        edad = scanner.nextInt();

        System.out.print("Ingresa tu altura en metros (ejemplo: 1.75): ");
        altura = scanner.nextDouble();

        scanner.close();

        System.out.println("\n¡Hola " + nombre + "! Tienes " + edad + " años y mides " + altura + " metros.");
    }
}
