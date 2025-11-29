package Parqueadero.domain;

public class EspacioParqueadero {
    private int numeroEspacio;
    private String tipoPermitido; // "carro" o "moto"
    private boolean disponible; // true = disponible, false = ocupado
    private Vehiculo vehiculoAsignado; // null si está disponible

    public EspacioParqueadero(int numeroEspacio, String tipoPermitido) {
        this.numeroEspacio = numeroEspacio;
        this.tipoPermitido = tipoPermitido;
        this.disponible = true;
        this.vehiculoAsignado = null;
    }

    public void asignarVehiculo(Vehiculo vehiculo) {
        if (!disponible) {
            throw new IllegalStateException("El espacio ya está ocupado.");
        }
        this.vehiculoAsignado = vehiculo;
        this.disponible = false;
    }

    public void liberarEspacio() {
        this.vehiculoAsignado = null;
        this.disponible = true;
    }

    // Getters
    public int getNumeroEspacio() {
        return numeroEspacio;
    }

    public String getTipoPermitido() {
        return tipoPermitido;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public Vehiculo getVehiculoAsignado() {
        return vehiculoAsignado;
    }

    @Override
    public String toString() {
        return "EspacioParqueadero{" +
                "numeroEspacio=" + numeroEspacio +
                ", tipoPermitido='" + tipoPermitido + '\'' +
                ", disponible=" + disponible +
                ", vehiculoAsignado=" + (vehiculoAsignado != null ? vehiculoAsignado.getPlaca() : "Ninguno") +
                '}';
    }
}