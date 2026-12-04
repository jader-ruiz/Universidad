package edu.universidad.estructuradatos.listas.listasenlazadas.doblemente;

import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;

public class Aerolinea {
    LinkedList<Pasajero> lk;

    public Aerolinea(){
        lk = new LinkedList<>();
    }

    public void ingresar(Pasajero p){
        lk.add(p);
    }

    public void imprimir(){
        System.out.println();
        vacia();
        lk.forEach(System.out::println);
        System.out.println();
    }

    public void menoresDoce(){
        System.out.println();
        vacia();
        lk.forEach(pasajeros -> {
            if(pasajeros.getEdad() <= 12){
                System.out.println(pasajeros);
            }
        });
    }

    public void imprimirAlrevez(){
        System.out.println();
        vacia();
        descender();
        System.out.println();
    }

    public void ultimosCinco(){
        System.out.println();
        vacia();
        if(lk.size() < 5){
            System.out.println("No hay mas de 5 personas...");
            return;
        }
        System.out.println("\nUltimas cinco personas:");
        for(int i = lk.size()-5; i < lk.size(); i++){
            System.out.println(lk.get(i));
        }
    }

    public void porEdad(){
        System.out.println();
        vacia();
        LinkedList<Pasajero> lkAux = new LinkedList<>(lk);
        lkAux.sort(Comparator.comparingInt(Pasajero::getEdad));
        lkAux.forEach(System.out::println);
    }

    public void vacia(){
        if(lk.isEmpty()){
            System.out.println("No hay nadie en la lista...");
            return;
        }
    }

    public void descender(){
        Iterator<Pasajero> it = lk.descendingIterator();
        while (it.hasNext()) {
            Pasajero e = it.next();
            System.out.println(e);
        }
    }

}
