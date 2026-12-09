package edu.universidad.programacionintermedia.interfacesjava.empleados;

import edu.universidad.programacionintermedia.interfacesjava.contratos.Notificable;
import edu.universidad.programacionintermedia.interfacesjava.contratos.Pagable;

public class EmpleadoPorHoras extends Empleado implements Pagable, Notificable {
    private double valorHoras;
    private int horasTrabajadas;
    private String telefono;

    public EmpleadoPorHoras(String nombre, String id, String cargo, double valorHora, int horas, String telefono){
        super(nombre, id, cargo);
        this.valorHoras = valorHora;
        this.horasTrabajadas = horas;
        this.telefono = telefono;
    }

    @Override 
    public double calcularPago(){
        return valorHoras * horasTrabajadas;
    }

    @Override 
    public void notificar(String mensaje){
        System.out.println("SMS a " + telefono + ": " + mensaje);
    }

    @Override 
    public String obtenerContacto(){
        return telefono;
    }
}
