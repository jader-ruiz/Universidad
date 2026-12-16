package edu.universidad.programacionintermedia.solidprincipios.l;

public class App {
    public static void main(String[] args) {
        Vehiculo carro = new Carro("Renault",220);
        Vehiculo bicicleta = new Bicicleta("GW",50);
        Vehiculo biciElectrica = new BicicletaElectrica("Lomar",80);

        Vehiculo[] flota = {carro,bicicleta,biciElectrica};

        for(Vehiculo v : flota){
            v.acelerar();
        }
    }
    
}
