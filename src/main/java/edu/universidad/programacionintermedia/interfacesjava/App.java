package edu.universidad.programacionintermedia.interfacesjava;

import edu.universidad.programacionintermedia.interfacesjava.contratos.Notificable;
import edu.universidad.programacionintermedia.interfacesjava.contratos.Pagable;
import edu.universidad.programacionintermedia.interfacesjava.contratos.Reportable;
import edu.universidad.programacionintermedia.interfacesjava.empleados.Empleado;
import edu.universidad.programacionintermedia.interfacesjava.empleados.EmpleadoPorHoras;
import edu.universidad.programacionintermedia.interfacesjava.empleados.EmpleadoTiempoCompleto;

public class App {
    public static void main(String[] args) {
      EmpleadoTiempoCompleto emp1 = new EmpleadoTiempoCompleto(
            "Ana Torres", "E001", "Desarrolladora",4500000,"ana@empresa.com"
        );

        EmpleadoPorHoras emp2 = new EmpleadoPorHoras(
            "Carlos Rios","E002","Consultor",50000, 80, "300-1234567"
        );  

        System.out.println("=== PAGOS ===");
        Pagable[] pagables = {emp1,emp2};

        for(Pagable p : pagables){
            System.out.println(p.obtenerDetallePago());
        }

        System.out.println("\n=== NOTIFICACIONES ===");

        Notificable[] notificables = {emp1, emp2};

        for(Notificable n : notificables){
            n.notificar("Su pago ha sido procesado");
        }

        System.out.println("\n=== REPORTES ===");
        Empleado[] empleados = {emp1, emp2};
        for(Empleado e: empleados){
            if(e instanceof Reportable){
                Reportable r = (Reportable) e;
                System.out.println(r.generarReporte());
            }else{
                System.out.println(e.getNombre() + " no genera reporte");
            }
        }

        System.out.println("\n=== CONSTANTE DE INTERFAZ ===");
        System.out.println("Salario minimo: $" + Pagable.SALARIO_MINIMO);

        System.out.println("\n=== VERIFICAR CONTRATOS ===");
        System.out.println("Empleado 1 es Pagable:  " + (emp1 instanceof Pagable));
        System.out.println("Empleado 1 es Reportable:   " + (emp1 instanceof Reportable));
        System.out.println("Empleado 2 es Pagable:  " + (emp2 instanceof Pagable));
        System.out.println("Empleado 2 es Reportable:   " + (emp2 instanceof Reportable));

    }
}
