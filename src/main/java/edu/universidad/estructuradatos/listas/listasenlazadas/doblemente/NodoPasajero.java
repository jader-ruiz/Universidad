package edu.universidad.estructuradatos.listas.listasenlazadas.doblemente;

public class NodoPasajero {
    private Pasajero pasajero;
    private NodoPasajero anterior;
    private NodoPasajero siguiente;

    public NodoPasajero(Pasajero pasajero) {
        this.pasajero = pasajero;
        this.anterior = null;
        this.siguiente = null;
    }

    public Pasajero getPasajero() {
        return pasajero;
    }

    public NodoPasajero getAnterior() {
        return anterior;
    }

    public void setAnterior(NodoPasajero anterior) {
        this.anterior = anterior;
    }

    public NodoPasajero getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoPasajero siguiente) {
        this.siguiente = siguiente;
    }
}
