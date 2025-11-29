package Parqueadero;

import Parqueadero.domain.Vehiculo;
import Parqueadero.service.GestionParqueadero;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        GestionParqueadero gestion = new GestionParqueadero();
        Scanner scanner = new Scanner(System.in);
        
        // Inicializar espacios: 3 para carros, 2 para motos (puedes cambiar estos números)
        gestion.inicializarEspacios(3, 2);
        
        boolean continuar = true;
        
        while (continuar) {
            System.out.println("--- Menú del Parqueadero ---");
            System.out.println("1. Registrar un vehículo");
            System.out.println("2. Asignar espacio a un vehículo registrado");
            System.out.println("3. Mostrar espacios disponibles");
            System.out.println("4. Liberar un espacio");
            System.out.println("5. Salir");
            System.out.print("Elige una opción: ");
            
            int opcion = scanner.nextInt();
            scanner.nextLine(); // Consumir el salto de línea
            
            switch (opcion) {
                case 1:
                    // Registrar vehículo con inputs del usuario
                    System.out.print("Ingresa la placa del vehículo: ");
                    String placa = scanner.nextLine();
                    
                    String tipo;
                    do {
                        System.out.print("Ingresa el tipo (carro o moto): ");
                        tipo = scanner.nextLine().toLowerCase();
                        if (!tipo.equals("carro") && !tipo.equals("moto")) {
                            System.out.println("Tipo inválido. Debe ser 'carro' o 'moto'.");
                        }
                    } while (!tipo.equals("carro") && !tipo.equals("moto"));
                    
                    System.out.print("Ingresa el nombre del propietario: ");
                    String propietario = scanner.nextLine();
                    
                    Vehiculo vehiculo = new Vehiculo(placa, tipo, propietario);
                    gestion.registrarVehiculo(vehiculo);
                    System.out.println("Vehículo registrado exitosamente: " + vehiculo);
                    break;
                
                case 2:
                    // Asignar espacio (el sistema busca automáticamente el primer disponible del tipo correcto)
                    if (gestion.getVehiculosRegistrados().isEmpty()) {
                        System.out.println("No hay vehículos registrados.");
                    } else {
                        System.out.println("Vehículos registrados:");
                        for (int i = 0; i < gestion.getVehiculosRegistrados().size(); i++) {
                            System.out.println((i + 1) + ". " + gestion.getVehiculosRegistrados().get(i));
                        }
                        System.out.print("Elige el número del vehículo a asignar: ");
                        int indice = scanner.nextInt() - 1;
                        scanner.nextLine(); // Consumir salto de línea
                        
                        if (indice >= 0 && indice < gestion.getVehiculosRegistrados().size()) {
                            Vehiculo veh = gestion.getVehiculosRegistrados().get(indice);
                            gestion.asignarEspacio(veh);
                        } else {
                            System.out.println("Número inválido.");
                        }
                    }
                    break;
                
                case 3:
                    // Mostrar espacios disponibles
                    gestion.mostrarEspaciosDisponibles();
                    break;
                
                case 4:
                    // Liberar espacio
                    System.out.print("Ingresa el número del espacio a liberar: ");
                    int numeroEspacio = scanner.nextInt();
                    scanner.nextLine(); // Consumir salto de línea
                    gestion.liberarEspacio(numeroEspacio);
                    break;
                
                case 5:
                    // Salir
                    continuar = false;
                    System.out.println("Saliendo del sistema...");
                    break;
                
                default:
                    System.out.println("Opción inválida. Intenta de nuevo.");
            }
        }
        
        scanner.close();
    }
}