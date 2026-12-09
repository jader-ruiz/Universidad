package edu.universidad.programacionintermedia.interfacesjava.empleados;

public class Empleado {
    String nombre;
    String id;
    String cargo;

    public Empleado(String nombre, String id, String cargo){
        this.nombre = nombre;
        this.id = id;
        this.cargo = cargo;
    }

    public String getNombre() {
        return nombre;
    }
    public String getCargo() {
        return cargo;
    }
    public String getId() {
        return id;
    }
}
