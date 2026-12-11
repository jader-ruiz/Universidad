package edu.universidad.programacionintermedia.solidprincipios.o;

public class App {
    public static void main(String[] args) {
        FiguraAbstracta[] f = {
            new Rectangulo(2, 5),
            new Circulo(23.12),
            new Triangulo(5,21.2)
        };

        for(FiguraAbstracta figuras : f){
            System.out.println("Area: " + CalculadorArea.calcular(figuras));
        }
    }
}
