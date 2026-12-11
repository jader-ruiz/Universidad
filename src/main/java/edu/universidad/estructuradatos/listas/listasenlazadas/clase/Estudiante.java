package edu.universidad.estructuradatos.listas.listasenlazadas.clase;

public class Estudiante {
    private String codigo;
    private String nombresApellidos;
    private String genero; // "Femenino" o "Masculino" (o "F" / "M")
    private double promedio;

    public Estudiante(String codigo, String nombresApellidos, String genero, double promedio) {
        this.codigo = codigo;
        this.nombresApellidos = nombresApellidos;
        this.genero = genero;
        this.promedio = promedio;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombresApellidos() {
        return nombresApellidos;
    }

    public void setNombresApellidos(String nombresApellidos) {
        this.nombresApellidos = nombresApellidos;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public double getPromedio() {
        return promedio;
    }

    public void setPromedio(double promedio) {
        this.promedio = promedio;
    }

    @Override
    public String toString() {
        return String.format("Código: %-8s | Nombre: %-25s | Género: %-10s | Promedio: %.2f",
                codigo, nombresApellidos, genero, promedio);
    }
}
