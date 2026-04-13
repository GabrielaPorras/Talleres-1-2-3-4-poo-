package poo.taller1;

public class Estudiante {
    private String nombre;
    private int edad;
    private String curso;

    // 1. Constructor por defecto
    public Estudiante() {
        this.nombre = "Sin asignar";
        this.edad = 0;
        this.curso = "No matriculado";
    }

    // 2. Constructor con dos parámetros
    public Estudiante(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
        this.curso = "Básico"; // Valor por defecto
    }

    // 3. Constructor con todos los parámetros usando this() para llamar al anterior
    public Estudiante(String nombre, int edad, String curso) {
        this(nombre, edad); // Llama al constructor de 2 parámetros
        this.curso = curso;
    }

    @Override
    public String toString() {
        return "Estudiante [Nombre: " + nombre + ", Edad: " + edad + ", Curso: " + curso + "]";
    }
}