package edu.universidad.programacionintermedia.arraylist;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> frutas = new ArrayList<>();

        frutas.add("Mango");
        frutas.add("Banano");
        frutas.add("Naranja");
        frutas.add(1,"Fresa");

        System.out.println("---- STEP 1 ----");
        System.out.println(frutas);

        String primera = frutas.get(0);
        String segunda = frutas.get(1);
        System.out.println("\n---- STEP 2 ----");
        System.out.println("[" + primera + ", " + segunda + "]");

        frutas.set(0, "Papaya");
        System.out.println("\n---- STEP 3 ----");
        System.out.println(frutas);

        // Posicion -> Indice
        System.out.println("\n---- STEP 10 ----");
        for(int i = 0; i < frutas.size(); i++)
            System.out.println(i + ": " + frutas.get(i));

        System.out.println("\n---- STEP 11 ----");
        int i = 0;
        while(i < frutas.size()){
            System.out.println(frutas.get(i));
            i++;
        }

        frutas.remove(2);
        frutas.remove("Fresa");
        System.out.println("\n---- STEP 4 ----");
        System.out.println(frutas);

        System.out.println("\n---- STEP 5 ----");
        System.out.println(frutas.size());

        System.out.println("\n---- STEP 6 ----");
        System.out.println(frutas.contains("Naranja"));
        System.out.println(frutas.contains("Banano"));

        System.out.println("\n---- STEP 9 ----");
        for(String fruta : frutas){
            System.out.println(fruta);
        }

        System.out.println("\n---- STEP 7 ----");
        System.out.println(frutas.isEmpty());

        System.out.println("\n---- STEP 8 ----");
        frutas.clear();
        System.out.println(frutas);

        


    }
}
