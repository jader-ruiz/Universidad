package edu.universidad.programacionintermedia.poo.interfaces;

public class Main {
    public static void main(String[] args) {
        Pato p = new Pato();
        Aguila a = new Aguila();

        p.correr();
        p.volar();
        p.nadar();

        a.correr();
        a.volar();
    }
}
