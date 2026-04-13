package poo.taller1;

import java.util.Scanner;

public class MainTaller1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- PROYECTO INTEGRADOR: TALLER 1 ---");

        // 1. Ingresar datos para Libro
        System.out.println("\nIngresa el título del libro:");
        String titulo = scanner.nextLine();
        System.out.println("Ingresa el autor:");
        String autor = scanner.nextLine();
        System.out.println("Ingresa el número de páginas:");
        int paginas = scanner.nextInt();
        scanner.nextLine();

        Libro libro = new Libro(titulo, autor, paginas);

        // 2. Ingresar datos para Cuenta Bancaria
        System.out.println("\nIngresa el número de la cuenta bancaria:");
        String numCuenta = scanner.nextLine();
        System.out.println("Ingresa el tipo de cuenta (Ahorros/Corriente):");
        String tipo = scanner.nextLine();

        CuentaBancaria cuenta = new CuentaBancaria(numCuenta, tipo);

        // 3. Ingresar datos para Estudiante
        System.out.println("\nIngresa el nombre del estudiante:");
        String nombre = scanner.nextLine();
        System.out.println("Ingresa la edad:");
        int edad = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Ingresa el curso:");
        String curso = scanner.nextLine();

        Estudiante estudiante = new Estudiante(nombre, edad, curso); // Usando constructor que llama a this()

        // Mostrar resultados usando toString()
        System.out.println("\n--- RESULTADOS ---");
        System.out.println(libro.toString());
        System.out.println(cuenta.toString());
        System.out.println(estudiante.toString());

        scanner.close();
    }
}
