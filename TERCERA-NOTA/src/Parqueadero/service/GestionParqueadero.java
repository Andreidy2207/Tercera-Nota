package Parqueadero.service;

import Parqueadero.domain.EspacioParqueadero;
import Parqueadero.domain.Vehiculo;

import java.util.ArrayList;
import java.util.List;

public class GestionParqueadero {
    private List<Vehiculo> vehiculosRegistrados;
    private List<EspacioParqueadero> espacios;

    public GestionParqueadero() {
        this.vehiculosRegistrados = new ArrayList<>();
        this.espacios = new ArrayList<>();
    }

    // Inicializar espacios (ejemplo: 5 espacios para carros y 5 para motos)
    public void inicializarEspacios(int numCarros, int numMotos) {
        for (int i = 1; i <= numCarros; i++) {
            espacios.add(new EspacioParqueadero(i, "carro"));
        }
        for (int i = numCarros + 1; i <= numCarros + numMotos; i++) {
            espacios.add(new EspacioParqueadero(i, "moto"));
        }
    }

    // Registrar un vehículo
    public void registrarVehiculo(Vehiculo vehiculo) {
        vehiculosRegistrados.add(vehiculo);
    }

    // Mostrar espacios disponibles
    public void mostrarEspaciosDisponibles() {
        System.out.println("Espacios disponibles:");
        for (EspacioParqueadero espacio : espacios) {
            if (espacio.isDisponible()) {
                System.out.println(espacio);
            }
        }
    }

    // Asignar un espacio a un vehículo (verifica tipo)
    public boolean asignarEspacio(Vehiculo vehiculo) {
        for (EspacioParqueadero espacio : espacios) {
            if (espacio.isDisponible() && espacio.getTipoPermitido().equals(vehiculo.getTipo())) {
                espacio.asignarVehiculo(vehiculo);
                System.out.println("Vehículo " + vehiculo.getPlaca() + " asignado al espacio " + espacio.getNumeroEspacio());
                return true;
            }
        }
        System.out.println("No hay espacios disponibles para el tipo " + vehiculo.getTipo());
        return false;
    }

    // Liberar un espacio por número
    public void liberarEspacio(int numeroEspacio) {
        for (EspacioParqueadero espacio : espacios) {
            if (espacio.getNumeroEspacio() == numeroEspacio) {
                espacio.liberarEspacio();
                System.out.println("Espacio " + numeroEspacio + " liberado.");
                return;
            }
        }
        System.out.println("Espacio no encontrado.");
    }

    // Getters para listas (opcional, para acceso externo)
    public List<Vehiculo> getVehiculosRegistrados() {
        return vehiculosRegistrados;
    }

    public List<EspacioParqueadero> getEspacios() {
        return espacios;
    }
}