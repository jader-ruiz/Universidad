package edu.universidad.programacionintermedia.interfacesjava.empleados;

import edu.universidad.programacionintermedia.interfacesjava.contratos.Notificable;
import edu.universidad.programacionintermedia.interfacesjava.contratos.Pagable;
import edu.universidad.programacionintermedia.interfacesjava.contratos.Reportable;

public class EmpleadoTiempoCompleto extends Empleado
    implements Pagable, Notificable, Reportable {

    private double salarioMensual;
    private String correo;

    public EmpleadoTiempoCompleto(String nombre, String id, String cargo, double salario, String correo){
        super(nombre, id, cargo);
        this.salarioMensual = salario;
        this.correo = correo;
    }

    @Override
    public double calcularPago(){
        return salarioMensual;
    }

    @Override 
    public String obtenerDetallePago(){
        return "Empleado tiempo completo | Salario fijo: $" + salarioMensual;
    }

    @Override
    public void notificar(String mensaje){
        System.out.println("Correo a " + correo + ": " + mensaje);
    }

    @Override 
    public String obtenerContacto(){
        return correo;
    }

    @Override 
    public String generarReporte(){
        return "=== REPORTE ===" +
        "\nNombre: " + getNombre() +
        "\nID: " + getId() +
        "\nCargo: " + getCargo() +
        "\nTipo: Tiempo completo" +
        "\nPago: $" + calcularPago();
    }
    
}
