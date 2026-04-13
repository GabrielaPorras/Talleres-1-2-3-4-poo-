package poo.taller2;

public class EvitarErroresThis {
    private String mensaje = "Hola, soy un atributo";

    /* 1. Error intencional :
    public static void mostrarMensajeIncorrecto() {
        System.out.println(this.mensaje); // ERROR: No se puede usar this en un contexto estático
    }
    */

    // 2. Corrección: El método debe ser de instancia (no estático) para usar 'this'
    public void mostrarMensajeCorrecto() {
        System.out.println(this.mensaje);
    }
}