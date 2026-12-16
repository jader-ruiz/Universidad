package edu.universidad.programacionintermedia.solidprincipios.i;

public class Avioneta implements Terreste, Aereo{

    @Override 
    public void andarTierra(){
        System.out.println("La avioneta rueda por la pista...");
    }

    @Override 
    public void volar(){
        System.out.println("La avioneta esta volando..");
    }
    
}
