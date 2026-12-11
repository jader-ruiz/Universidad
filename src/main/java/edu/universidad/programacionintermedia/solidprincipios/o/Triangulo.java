package edu.universidad.programacionintermedia.solidprincipios.o;

public class Triangulo extends FiguraAbstracta {
    private double base;
    private double altura;

    public Triangulo(double base, double altura){
        this.base = base;
        this.altura = altura;
    }

    @Override 
    public double calcularArea(){
        return (base * altura) / 2;
    }
}
