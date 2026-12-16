package edu.universidad.programacionintermedia.solidprincipios.l;

public class Carro extends Vehiculo implements ConMotor {
    public Carro(String marca, int velocidadMax){
        super(marca, velocidadMax);
    }
    
    @Override 
    public void acelerar(){
        acelerarConMotor();
    }

    @Override 
    public void acelerarConMotor(){
        System.out.println(marca + " esta acelerando con motor...");
    }
}
