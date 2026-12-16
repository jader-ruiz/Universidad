package edu.universidad.programacionintermedia.solidprincipios.l;

public class Bicicleta extends Vehiculo {
    public Bicicleta(String marca, int velocidadMax){
        super(marca, velocidadMax);
    }

    @Override 
    public void acelerar(){
        System.out.println(marca + " Acelerando con pedal...");
    }
}
