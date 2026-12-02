package edu.universidad.estructuradatos.listas.listasenlazadas.taller;

public class Empleado {
    private String cedula;
    private String nombre;
    private double sueldo;
    private String genero; // "M" o "F"
    private int edad;

    public Empleado(String cedula, String nombre, double sueldo, String genero, int edad) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.sueldo = sueldo;
        this.genero = genero;
        this.edad = edad;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getSueldo() {
        return sueldo;
    }

    public void setSueldo(double sueldo) {
        this.sueldo = sueldo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    @Override
    public String toString() {
        return String.format(
                "Cédula: %s | Nombre: %s | Sueldo: $%,.2f | Género: %s | Edad: %d",
                cedula, nombre, sueldo, genero, edad
        );
    }
}