package edu.universidad.estructuradatos.listas.listasenlazadas.taller;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        ListaEmpleados lista = new ListaEmpleados();

        // Carga inicial de empleados
        lista.agregarEmpleado(new Empleado("1010", "Carlos Mendoza", 2_200_000, "M", 32));
        lista.agregarEmpleado(new Empleado("1020", "Ana Gómez", 1_800_000, "F", 22));
        lista.agregarEmpleado(new Empleado("1030", "Luis Herrera", 1_400_000, "M", 29));
        lista.agregarEmpleado(new Empleado("1040", "Valeria Ruiz", 2_500_000, "F", 24));
        lista.agregarEmpleado(new Empleado("1050", "Andrés Castro", 3_100_000, "M", 38));
        lista.agregarEmpleado(new Empleado("1060", "Sofía Vargas", 1_950_000, "F", 27));

        // Requerimiento 1
        System.out.println("=== 1. HOMBRES (25-40 AÑOS) CON SUELDO > $1.500.000 ===");
        imprimirLista(lista.obtenerHombresRangoEdadYSueldo());

        // Requerimiento 2
        System.out.println("\n=== 2. MUJERES MENORES DE 25 AÑOS (CANDIDATAS A BECAS) ===");
        imprimirLista(lista.obtenerCandidatasBecas());

        // Requerimiento 3
        System.out.println("\n=== 3. LISTA ORDENADA POR NOMBRE DESCENDENTE (Z-A) ===");
        lista.ordenarPorNombreDescendente();
        imprimirLista(lista.obtenerTodos());

        // Requerimiento 4
        System.out.println("\n=== 4. PRIMER Y ÚLTIMO EMPLEADO EN LA LISTA ===");
        Empleado[] extremos = lista.obtenerPrimerYUltimoEmpleado();
        System.out.println("Primero: " + (extremos[0] != null ? extremos[0] : "No disponible"));
        System.out.println("Último : " + (extremos[1] != null ? extremos[1] : "No disponible"));

        // Requerimiento 5
        System.out.println("\n=== 5. BÚSQUEDA DE EMPLEADO ('Sofía Vargas') ===");
        String nombreABuscar = "Sofía Vargas";
        Empleado encontrado = lista.buscarEmpleadoPorNombre(nombreABuscar);
        if (encontrado != null) {
            System.out.println("Sí se encuentra trabajando en Editorial Titanes S.A. -> " + encontrado);
        } else {
            System.out.println("No se encontró al empleado '" + nombreABuscar + "' en la empresa.");
        }
    }

    private static void imprimirLista(List<Empleado> empleados) {
        if (empleados.isEmpty()) {
            System.out.println("No hay registros que cumplan el criterio.");
            return;
        }
        for (Empleado emp : empleados) {
            System.out.println(" - " + emp);
        }
    }
}
