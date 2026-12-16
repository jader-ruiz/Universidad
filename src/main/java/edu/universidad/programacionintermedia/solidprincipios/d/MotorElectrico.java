package edu.universidad.programacionintermedia.solidprincipios.d;

public class MotorElectrico implements Motor{
    @Override 
    public void encender(){
        System.out.println("Motor electrico encendido en silencio...");
    }
}
