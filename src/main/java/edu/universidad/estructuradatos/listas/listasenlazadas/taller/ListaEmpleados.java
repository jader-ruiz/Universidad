package edu.universidad.estructuradatos.listas.listasenlazadas.taller;

import java.util.ArrayList;
import java.util.List;

public class ListaEmpleados {
    private NodoEmpleado cabeza;

    public ListaEmpleados() {
        this.cabeza = null;
    }

    public boolean estaVacia() {
        return cabeza == null;
    }

    public void agregarEmpleado(Empleado empleado) {
        NodoEmpleado nuevo = new NodoEmpleado(empleado);
        if (cabeza == null) {
            cabeza = nuevo;
            return;
        }
        NodoEmpleado actual = cabeza;
        while (actual.getSiguiente() != null) {
            actual = actual.getSiguiente();
        }
        actual.setSiguiente(nuevo);
    }

    public List<Empleado> obtenerTodos() {
        List<Empleado> lista = new ArrayList<>();
        NodoEmpleado actual = cabeza;
        while (actual != null) {
            lista.add(actual.getDato());
            actual = actual.getSiguiente();
        }
        return lista;
    }

    // 1. Hombres entre 25 a 40 años con sueldo superior a $1.500.000
    public List<Empleado> obtenerHombresRangoEdadYSueldo() {
        List<Empleado> filtrados = new ArrayList<>();
        NodoEmpleado actual = cabeza;
        while (actual != null) {
            Empleado emp = actual.getDato();
            boolean esHombre = "M".equalsIgnoreCase(emp.getGenero());
            boolean edadValida = emp.getEdad() >= 25 && emp.getEdad() <= 40;
            boolean sueldoValido = emp.getSueldo() > 1_500_000.0;

            if (esHombre && edadValida && sueldoValido) {
                filtrados.add(emp);
            }
            actual = actual.getSiguiente();
        }
        return filtrados;
    }

    // 2. Empleadas mujeres menores de 25 años para becas educativas
    public List<Empleado> obtenerCandidatasBecas() {
        List<Empleado> candidatas = new ArrayList<>();
        NodoEmpleado actual = cabeza;
        while (actual != null) {
            Empleado emp = actual.getDato();
            if ("F".equalsIgnoreCase(emp.getGenero()) && emp.getEdad() < 25) {
                candidatas.add(emp);
            }
            actual = actual.getSiguiente();
        }
        return candidatas;
    }

    // 3. Organizar la lista por nombres en forma descendente (Z -> A)
    public void ordenarPorNombreDescendente() {
        if (cabeza == null || cabeza.getSiguiente() == null) {
            return;
        }

        boolean huboCambio;
        do {
            huboCambio = false;
            NodoEmpleado actual = cabeza;
            while (actual.getSiguiente() != null) {
                NodoEmpleado siguiente = actual.getSiguiente();
                String nombreActual = actual.getDato().getNombre();
                String nombreSiguiente = siguiente.getDato().getNombre();

                // Si nombreActual va alfabéticamente ANTES que nombreSiguiente,
                // se intercambian para lograr orden descendente (Z a A)
                if (nombreActual.compareToIgnoreCase(nombreSiguiente) < 0) {
                    Empleado temp = actual.getDato();
                    actual.setDato(siguiente.getDato());
                    siguiente.setDato(temp);
                    huboCambio = true;
                }
                actual = siguiente;
            }
        } while (huboCambio);
    }

    // 4. Mostrar el primer y último empleado guardado en la L.E.S.
    public Empleado[] obtenerPrimerYUltimoEmpleado() {
        if (cabeza == null) {
            return new Empleado[]{null, null};
        }
        Empleado primero = cabeza.getDato();
        NodoEmpleado actual = cabeza;
        while (actual.getSiguiente() != null) {
            actual = actual.getSiguiente();
        }
        Empleado ultimo = actual.getDato();
        return new Empleado[]{primero, ultimo};
    }

    // 5. Buscar si el empleado XXX se encuentra trabajando en la empresa
    public Empleado buscarEmpleadoPorNombre(String nombreBuscado) {
        if (nombreBuscado == null || nombreBuscado.isBlank()) {
            return null;
        }
        NodoEmpleado actual = cabeza;
        while (actual != null) {
            if (actual.getDato().getNombre().equalsIgnoreCase(nombreBuscado.trim())) {
                return actual.getDato();
            }
            actual = actual.getSiguiente();
        }
        return null;
    }
}
