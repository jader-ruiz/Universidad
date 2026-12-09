package edu.universidad.programacionintermedia.interfacesjava.contratos;

public interface Pagable {
    double calcularPago();

    double SALARIO_MINIMO = 1300000.0;

    default String obtenerDetallePago(){
        return "Pago calculado: $" + calcularPago();
    }
}
