package edu.universidad.programacionintermedia.solidprincipios.i;

public class VehiculoAnfibio implements Terreste, Acuatico{

    @Override 
    public void andarTierra(){
        System.out.println("El vehiculo anfibio anda por la tierra...");
    }

    @Override 
    public void navegar(){
        System.out.println("Esta navegando el vehiculo...");
    }
    
}
