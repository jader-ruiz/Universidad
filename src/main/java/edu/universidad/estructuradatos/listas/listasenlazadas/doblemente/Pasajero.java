package edu.universidad.estructuradatos.listas.listasenlazadas.doblemente;

public class Pasajero {
    private String cedula;
    private String nombre;
    private int edad;
    private int numPuesto;
    static private int sNumPuesto; 

    public Pasajero(String cedula, String nombre, int edad){
        this.cedula = cedula;
        this.nombre = nombre;
        this.edad = edad;
        numPuesto = ++sNumPuesto;
    }

    public String getCedula() {
        return cedula;
    }
    public int getEdad() {
        return edad;
    }
    public String getNombre() {
        return nombre;
    }
    public int getNumPuesto() {
        return numPuesto;
    }

    @Override 
    public String toString(){
        return cedula + ", nombre: " + nombre + ", edad: " + edad;
    }
}
