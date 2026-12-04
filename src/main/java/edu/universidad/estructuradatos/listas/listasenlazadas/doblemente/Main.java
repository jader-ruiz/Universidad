package edu.universidad.estructuradatos.listas.listasenlazadas.doblemente;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Aerolinea ae = new Aerolinea();
        Scanner sc = new Scanner(System.in);

        int opcion = 0;
        do {
            System.out.println("======== Bienvenido ========");
            System.out.println("1. Ingreso de Pasajero");
            System.out.println("2. Imprimir");
            System.out.println("3. Menores de 12 años");
            System.out.println("4. Imprimir alrevez");
            System.out.println("5. Ultimos cinco");
            System.out.println("6. Según edad");
            System.out.println("7. Salir");
            System.out.print("Digite su opcion: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1 ->{
                    sc.nextLine();
                    System.out.print("Cedula: ");
                    String cedula = sc.nextLine();
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Edad: ");
                    int edad = sc.nextInt();
                    
                    ae.ingresar(new Pasajero(cedula, nombre, edad));
                }
                case 2 -> ae.imprimir();
                case 3 -> ae.menoresDoce();
                case 4 -> ae.imprimirAlrevez();
                case 5 -> ae.ultimosCinco();
                case 6 -> ae.porEdad();
                case 7 -> System.exit(0);
                default -> System.out.println("Numero invalido...");
            }
        } while (opcion != 7);
    }
}
