package edu.universidad.programacionintermedia.solidprincipios.d;

public class App {
    public static void main(String[] args) {
        Carro carroGasolina = new Carro(new MotorGasolina());
        carroGasolina.arrancar();

        Carro carroElectrico = new Carro(new MotorElectrico());
        carroElectrico.arrancar();
    }
}
