package poo.taller2;

public class Estudiante {
    private String nombre;
    private int edad;

    // Constructor por defecto que llama a otro constructor usando this()
    public Estudiante() {
        this("Invitado", 18);
    }

    // Constructor con parámetros
    public Estudiante(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public void mostrarDetalles() {
        System.out.println("Estudiante: " + this.nombre + " | Edad: " + this.edad);
    }
}