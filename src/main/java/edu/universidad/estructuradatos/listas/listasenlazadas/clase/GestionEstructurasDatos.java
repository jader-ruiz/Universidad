package edu.universidad.estructuradatos.listas.listasenlazadas.clase;

import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;

public class GestionEstructurasDatos {

    public static void main(String[] args) {
        // Lista doblemente enlazada mediante java.util.LinkedList
        LinkedList<Estudiante> listaEstudiantes = new LinkedList<>();

        // Carga inicial de estudiantes matriculados
        listaEstudiantes.add(new Estudiante("2026101", "Laura Sofía Gómez", "Femenino", 4.7));
        listaEstudiantes.add(new Estudiante("2026102", "Carlos Andrés Pérez", "Masculino", 3.9));
        listaEstudiantes.add(new Estudiante("2026103", "Valentina Ruiz Díaz", "Femenino", 4.8));
        listaEstudiantes.add(new Estudiante("2026104", "Mateo Silva Torres", "Masculino", 4.2));

        System.out.println("=== ESTADO INICIAL ===");
        mostrarEstudiantes(listaEstudiantes);

        // 1. Inscribir a dos nuevos estudiantes
        System.out.println("\n=== 1. INSCRIBIENDO DOS NUEVOS ESTUDIANTES ===");
        inscribirEstudiante(listaEstudiantes, new Estudiante("2026105", "Camila Herrera López", "Femenino", 4.6));
        inscribirEstudiante(listaEstudiantes, new Estudiante("2026106", "Juan David Rojas", "Masculino", 4.4));

        // 2. Mostrar todos los estudiantes registrados actualmente
        System.out.println("\n=== 2. TODOS LOS ESTUDIANTES REGISTRADOS ===");
        mostrarEstudiantes(listaEstudiantes);

        // 3. Buscar y mostrar al estudiante con el promedio más alto
        System.out.println("\n=== 3. ESTUDIANTE CON EL PROMEDIO MÁS ALTO ===");
        mostrarMejorPromedio(listaEstudiantes);

        // 4. Imprimir la lista desde el último elemento ingresado hasta el primero
        System.out.println("\n=== 4. LISTA EN ORDEN INVERSO (DEL ÚLTIMO AL PRIMERO) ===");
        imprimirInverso(listaEstudiantes);

        // 5. Listar las estudiantes mujeres con promedios superiores a 4.5
        System.out.println("\n=== 5. RECONOCIMIENTO: MUJERES CON PROMEDIO SUPERIOR A 4.5 ===");
        listarMujeresDestacadas(listaEstudiantes);

        // 6. Ordenar la lista de estudiantes por promedio de mayor a menor
        System.out.println("\n=== 6. LISTA ORDENADA POR PROMEDIO (MAYOR A MENOR) ===");
        ordenarPorPromedioDescendente(listaEstudiantes);
        mostrarEstudiantes(listaEstudiantes);
    }

    // Funcionalidad 1: Inscribir estudiante al final de la lista
    public static void inscribirEstudiante(LinkedList<Estudiante> lista, Estudiante nuevo) {
        lista.addLast(nuevo);
        System.out.println("Inscrito: " + nuevo.getNombresApellidos());
    }

    // Funcionalidad 2: Mostrar todos los registros de inicio a fin
    public static void mostrarEstudiantes(LinkedList<Estudiante> lista) {
        if (lista.isEmpty()) {
            System.out.println("No hay estudiantes registrados.");
            return;
        }
        for (Estudiante est : lista) {
            System.out.println(est);
        }
    }

    // Funcionalidad 3: Buscar el estudiante con el promedio más alto
    public static void mostrarMejorPromedio(LinkedList<Estudiante> lista) {
        if (lista.isEmpty()) {
            System.out.println("La lista está vacía.");
            return;
        }
        Estudiante mejor = lista.getFirst();
        for (Estudiante est : lista) {
            if (est.getPromedio() > mejor.getPromedio()) {
                mejor = est;
            }
        }
        System.out.println(mejor);
    }

    // Funcionalidad 4: Recorrer desde el último nodo hasta el primero (doble enlace)
    public static void imprimirInverso(LinkedList<Estudiante> lista) {
        if (lista.isEmpty()) {
            System.out.println("La lista está vacía.");
            return;
        }
        // Opción A: Usando descendingIterator() propio de LinkedList
        Iterator<Estudiante> iteradorInverso = lista.descendingIterator();
        while (iteradorInverso.hasNext()) {
            System.out.println(iteradorInverso.next());
        }

        /* Opción B alternativa con ListIterator posicionado al final:
        ListIterator<Estudiante> it = lista.listIterator(lista.size());
        while (it.hasPrevious()) {
            System.out.println(it.previous());
        }
        */
    }

    // Funcionalidad 5: Filtrar mujeres con promedio > 4.5
    public static void listarMujeresDestacadas(LinkedList<Estudiante> lista) {
        boolean hayResultados = false;
        for (Estudiante est : lista) {
            if (est.getGenero().equalsIgnoreCase("Femenino") && est.getPromedio() > 4.5) {
                System.out.println(est);
                hayResultados = true;
            }
        }
        if (!hayResultados) {
            System.out.println("No se encontraron estudiantes mujeres con promedio superior a 4.5.");
        }
    }

    // Funcionalidad 6: Ordenar de mayor a menor según el promedio
    public static void ordenarPorPromedioDescendente(LinkedList<Estudiante> lista) {
        lista.sort(Comparator.comparingDouble(Estudiante::getPromedio).reversed());
    }
}
