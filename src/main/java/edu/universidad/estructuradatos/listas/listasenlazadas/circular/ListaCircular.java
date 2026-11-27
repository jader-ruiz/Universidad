package edu.universidad.estructuradatos.listas.listasenlazadas.circular;
import java.util.*;

public class ListaCircular {
    static Scanner teclado = new Scanner(System.in);
    Nodo cab;
    Nodo p;
    Nodo q;
    
    public ListaCircular(){
        cab = null;
        p = null;
        q = null;
    }

    public static void main(String[] args) {
        int op = 0;
        ListaCircular ps = new ListaCircular();
        do {
            System.out.println("Menú Principal");
            System.out.println("1. Insertar valor");
            System.out.println("2. Imprimir valores forma 1");
            System.out.println("3. Imprimir valores forma 2");
            System.out.println("4. Salir");
            System.out.print("Digite Opcion: ");
            op = teclado.nextInt();
            switch (op) {
                case 1 -> ps.leer();
                case 2 -> ps.imprimir1();
                case 3 -> ps.imprimir2();
                case 4 -> System.exit(0);
                default -> System.out.println("Numero invalido...");
            }
        } while (op != 4);
    }

    public void leer(){
        int x;
        System.out.print("Digite Numero: ");
        x = teclado.nextInt();

        Nodo nuevo = new Nodo(x);
        if(vacio()){
            cab = nuevo;
            p = nuevo;
            p.num = x;
            p.sig = cab;
        }else{
            nuevo.num = x;
            nuevo.sig = cab;
            p.sig = nuevo;
            p = nuevo;
        }
    }

    public boolean vacio(){
        return cab == null;
    }

    public void imprimir1(){
        String salida = "Lista de Numeros\n";
        for(p = cab; p.sig != cab; p = p.sig){
            salida += p.num + "\n";
        }
        salida += p.num + "\n";
        System.out.println(salida);
    }

    public void imprimir2(){
        String salida = "Lista de numeros\n";
        q = cab;
        salida += q.num + "\n";
        for(q = q.sig; q!=cab;q = q.sig){
            salida += q.num + "\n";
        }
        System.out.println(salida);
    }
}
