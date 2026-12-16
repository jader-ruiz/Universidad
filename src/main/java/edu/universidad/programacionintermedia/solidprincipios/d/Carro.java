package edu.universidad.programacionintermedia.solidprincipios.d;

public class Carro {
    private Motor motor;

    public Carro(Motor motor){
        this.motor = motor;
    }
    
    public void arrancar(){
        motor.encender();
    }
}
