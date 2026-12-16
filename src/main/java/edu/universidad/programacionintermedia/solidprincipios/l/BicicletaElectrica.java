package edu.universidad.programacionintermedia.solidprincipios.l;

public class BicicletaElectrica extends Vehiculo implements ConMotorElectrico {
    public BicicletaElectrica(String marca, int velocidadMax){
        super(marca, velocidadMax);
    }

    @Override
    public void acelerar(){
        acelerarMotorElectrico();
    }

    @Override 
    public void acelerarMotorElectrico(){
        System.out.println(marca + " acelerando con motor electrico...");
    }
}
