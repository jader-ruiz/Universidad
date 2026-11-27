package edu.universidad.programacionintermedia.arraylist.obj;

import java.util.ArrayList;
import java.util.Collections;

public class Main {
    public static void main(String[] args) {
        ArrayList<Estudiante> grupo = new ArrayList<>();

        grupo.add(new Estudiante("Ana Torres",   4.5));
        grupo.add(new Estudiante("Carlos Rios",  3.8));
        grupo.add(new Estudiante("Maria Lopez",  4.9));
        grupo.add(new Estudiante("Juan Perez",   2.5));

        // Mostrar todos
        for (Estudiante e : grupo) {
            System.out.println(e);
        }

        // Calcular promedio
        double suma = 0;
        for (Estudiante e : grupo) {
            suma += e.getNota();
        }
        System.out.println("Promedio: " + (suma / grupo.size()));

        // Buscar el mejor estudiante
        Estudiante mejor = grupo.get(0);

        for (Estudiante e : grupo) {
            if (e.getNota() > mejor.getNota()) {
                mejor = e;
            }
        }

        System.out.println("Mejor estudiante: " + mejor.getNombre());

        System.out.println("\n==================================\n");
        ArrayList<Integer> numeros = new ArrayList<>();
        numeros.add(5);
        numeros.add(2);
        numeros.add(8);
        numeros.add(1);
        numeros.add(9);

        // Ordenar de menor a mayor
        Collections.sort(numeros);
        System.out.println(numeros); // [1, 2, 5, 8, 9]

        // Ordenar de mayor a menor
        Collections.sort(numeros, Collections.reverseOrder());
        System.out.println(numeros); // [9, 8, 5, 2, 1]

        // Valor máximo y mínimo
        System.out.println(Collections.max(numeros)); // 9
        System.out.println(Collections.min(numeros)); // 1

        // Índice de un elemento
        int pos = numeros.indexOf(5); // 2 (posición en la lista ordenada)
        System.out.println(pos);
    }
}
