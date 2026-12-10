package edu.universidad.estructuradatos.listas.listasenlazadas.doblemente;
public class Aerolinea {
    private NodoPasajero cabeza;
    private NodoPasajero cola;
    private int cantidad;

    public Aerolinea() {
        cabeza = null;
        cola = null;
        cantidad = 0;
    }

    public void ingresar(Pasajero pasajero) {
        NodoPasajero nuevo = new NodoPasajero(pasajero);
        if (cabeza == null) {
            cabeza = nuevo;
            cola = nuevo;
        } else {
            nuevo.setAnterior(cola);
            cola.setSiguiente(nuevo);
            cola = nuevo;
        }
        cantidad++;
    }

    public void imprimir() {
        System.out.println();
        if (vacia()) return;
        NodoPasajero actual = cabeza;
        while (actual != null) {
            System.out.println(actual.getPasajero());
            actual = actual.getSiguiente();
        }
        System.out.println();
    }

    public void menoresDoce() {
        System.out.println();
        if (vacia()) return;
        NodoPasajero actual = cabeza;
        while (actual != null) {
            if (actual.getPasajero().getEdad() <= 12) {
                System.out.println(actual.getPasajero());
            }
            actual = actual.getSiguiente();
        }
    }

    public void imprimirAlrevez() {
        System.out.println();
        if (vacia()) return;
        NodoPasajero actual = cola;
        while (actual != null) {
            System.out.println(actual.getPasajero());
            actual = actual.getAnterior();
        }
        System.out.println();
    }

    public void ultimosCinco() {
        System.out.println();
        if (vacia()) return;
        if (cantidad < 5) {
            System.out.println("No hay mas de 5 personas...");
            return;
        }
        System.out.println("\nUltimas cinco personas:");
        NodoPasajero actual = cola;
        for (int i = 0; i < 4; i++) {
            actual = actual.getAnterior();
        }
        while (actual != null) {
            System.out.println(actual.getPasajero());
            actual = actual.getSiguiente();
        }
    }

    public void porEdad() {
        System.out.println();
        if (vacia()) return;

        Pasajero[] pasajeros = new Pasajero[cantidad];
        NodoPasajero actual = cabeza;
        for (int i = 0; i < cantidad; i++) {
            pasajeros[i] = actual.getPasajero();
            actual = actual.getSiguiente();
        }

        // Ordenamiento por insercion para mostrar por edad sin cambiar la lista original.
        for (int i = 1; i < pasajeros.length; i++) {
            Pasajero pasajero = pasajeros[i];
            int j = i - 1;
            while (j >= 0 && pasajeros[j].getEdad() > pasajero.getEdad()) {
                pasajeros[j + 1] = pasajeros[j];
                j--;
            }
            pasajeros[j + 1] = pasajero;
        }

        for (Pasajero pasajero : pasajeros) {
            System.out.println(pasajero);
        }
    }

    public boolean vacia() {
        if (cabeza == null) {
            System.out.println("No hay nadie en la lista...");
            return true;
        }
        return false;
    }
}
