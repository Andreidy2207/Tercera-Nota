package  EjerciciosUnidad1;

import java.util.Scanner; 

public class RetirosCuenta {
    public static void main(String[] args) {
        double dineroInicial, retiroSemanal, retirosTotal, dineroRestante;
        int semanas;

        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa el dinero inicial en la cuenta: $");
        dineroInicial = scanner.nextDouble();
        
        System.out.print("Ingresa el retiro semanal: $");
        retiroSemanal = scanner.nextDouble();
        
        System.out.print("Ingresa el número de semanas (ej. 4 para un mes): ");
        semanas = scanner.nextInt();

        scanner.close();

        retirosTotal = retiroSemanal * semanas;

        dineroRestante = dineroInicial - retirosTotal;
        
        System.out.println("--- Resultados ---");
        System.out.printf("Dinero inicial: ", dineroInicial);
        System.out.printf("Retiro semanal: ", retiroSemanal);
        System.out.printf("Número de semanas: ", semanas);
        System.out.printf("Total retirado: ", retirosTotal);
        
        if (dineroRestante >= 0) {
            System.out.printf("Dinero restante al final: ", dineroRestante);
        } else {
            System.out.printf("Dinero restante al final: (¡Saldo insuficiente!", dineroRestante);
        }
    }
}
