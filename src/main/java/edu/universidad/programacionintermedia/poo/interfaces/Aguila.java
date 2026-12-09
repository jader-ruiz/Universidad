package edu.universidad.programacionintermedia.poo.interfaces;

public class Aguila implements Volador, Corredor {
    public void volar(){
        System.out.println("Aguila volando alto...");
    }
    public void correr(){
        System.out.println("Aguila corriendo rapido...");
    }
}
