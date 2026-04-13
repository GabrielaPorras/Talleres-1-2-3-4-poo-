package poo.taller2;

public class Producto {
    private String nombre;
    private double precio;

    // Constructor usando this para diferenciar atributos de parámetros
    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    // Método para mostrar detalles
    public void mostrarProducto() {
        System.out.println("Producto: " + this.nombre + " | Precio: $" + this.precio);
    }
}
