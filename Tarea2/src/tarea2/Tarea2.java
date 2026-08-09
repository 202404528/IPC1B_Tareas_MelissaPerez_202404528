package tarea2;

import java.util.Scanner;

public class Tarea2 {

    // Método de validación de enteros con rango
    public static int leerEnteroValido(Scanner entrada, String mensaje, int min, int max) {
        int valor;
        while (true) {
            System.out.print(mensaje);
            if (entrada.hasNextInt()) {
                valor = entrada.nextInt();
                if (valor >= min && valor <= max) {
                    return valor;
                } else {
                    System.out.println("Error: El número debe estar entre " + min + " y " + max + ".");
                }
            } else {
                System.out.println("Error: Debe ingresar un número entero válido.");
                entrada.next(); // Limpia la entrada no válida
            }
        }
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        
        // Prueba de validación
        int edad = leerEnteroValido(entrada, "Ingrese su edad (1-100): ", 1, 100);
        System.out.println("Edad ingresada correctamente: " + edad);

        entrada.close();
    }
}