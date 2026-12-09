package edu.universidad.programacionintermedia.poo.interfaces;

public class Pato implements Volador, Nadador, Corredor {
    public void volar(){
        System.out.println("Pato volando...");
    }
    public void nadar(){
        System.out.println("Pato nadando...");
    }
    public void correr(){
        System.out.println("Pato corriendo...");
    }
}
