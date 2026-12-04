package edu.universidad.programacionintermedia.excepciones;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
         /* try {
            int[] num = {1,2,3};
            System.out.println(num[10]);
            
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error " + e.getMessage());
        }

        System.out.println("Pepe...");

        try {
            int resultado = 10/0;
        } catch (ArithmeticException e) {
            System.err.println("Error: no se puede dividir entre cero.");
            System.out.println("Detalle: " + e.getMessage());
        }

        try {
            String texto = null;
            System.out.println(texto.length());
        } catch (NullPointerException e) {
            System.err.println("Error: la variable no tiene valor asignado.");
        }

        try{
            String entrada = "abc";
            int numero = Integer.parseInt(entrada);
        } catch(NumberFormatException e){
            System.err.println("ERROR: '" + e.getMessage() + "' no es un numero valido");
        }

        try {
            int[] arr = {10, 20, 30};
            System.out.println(arr[5]); // solo existen índices 0, 1, 2
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: indice " + e.getMessage() + " no existe.");
        }

        try {
            String texto = null;
            int numero   = Integer.parseInt(texto);
            int resultado = numero / 0;

        } catch (NullPointerException e) {
            System.out.println("Variable nula: " + e.getMessage());

        } catch (NumberFormatException e) {
            System.out.println("Formato invalido: " + e.getMessage());

        } catch (ArithmeticException e) {
            System.out.println("Error aritmetico: " + e.getMessage());
        }

        try {
            // código con riesgo
        } catch (NumberFormatException | ArithmeticException e) {
            System.out.println("Error numerico: " + e.getMessage());
        }

        try {
            // código con riesgo
        } catch (Exception e) {
            // Exception es la superclase de todas las excepciones
            System.out.println("Ocurrio un error: " + e.getMessage());
        }

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Ingresa un numero: ");
            int numero = sc.nextInt();
            System.out.println("El doble es: " + (numero * 2));

        } catch (Exception e) {
            System.out.println("Debes ingresar un numero entero.");

        } finally {
            sc.close(); // se ejecuta siempre, haya o no error
            System.out.println("Scanner cerrado.");
        }

        try {
            int resultado = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());    // "/ by zero"
            System.out.println(e.getClass());      // class java.lang.ArithmeticException
            System.out.println(e.getClass().getSimpleName()); // ArithmeticException
            e.printStackTrace();                   // traza completa del error (útil para depurar)
        }*/

        /* try {
            System.out.println(calcularRaiz(25));  // 5.0
            System.out.println(calcularRaiz(-4));  // lanza excepción
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        } */

        Cuenta cuenta = new Cuenta(100000);
        try {
            cuenta.retirar(50000);   // OK
            cuenta.retirar(80000);   // lanza SaldoInsuficienteException
        } catch (SaldoInsuficienteException e) {
            System.out.println("Error bancario: " + e.getMessage());
        }

    }

    public static double calcularRaiz(double numero) {
    if (numero < 0) {
        throw new ArithmeticException("No se puede calcular la raiz de un numero negativo.");
    }
    return Math.sqrt(numero);
}

    
}
