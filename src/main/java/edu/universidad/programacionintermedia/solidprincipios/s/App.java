package edu.universidad.programacionintermedia.solidprincipios.s;

public class App {
    public static void main(String[] args) {
        Vehiculo carro = new Vehiculo("Renault",180);

        VehiculoRepositorio repo = new VehiculoRepositorio();
        repo.guardar(carro);

        VehiculoPdf pdf = new VehiculoPdf();
        pdf.generarPDF(carro);
    }
}
