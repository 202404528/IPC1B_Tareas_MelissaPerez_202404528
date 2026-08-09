package tarea2;

import java.util.Scanner;

public class Tarea2 {

    /* 
       Programa Tarea 2 IPC1.
       Demuestra el uso de métodos, validaciones, tipos primitivos y arreglos 1D y 2D.
    */

    // Método 1: Validación de enteros en rango (Responsabilidad: Validar)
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
                entrada.next(); // Limpiar entrada errónea
            }
        }
    }

    // Método 2: Lectura y llenado de datos (Responsabilidad: Entrada de datos 1D)
    public static int[] solicitarNotas(Scanner entrada, int cantidad) {
        int[] notas = new int[cantidad];
        for (int i = 0; i < cantidad; i++) {
            notas[i] = leerEnteroValido(entrada, "Ingrese la nota " + (i + 1) + " (0-100): ", 0, 100);
        }
        return notas;
    }

    // Método 3: Procesamiento de Arreglo Unidimensional (Responsabilidad: Procesar 1D)
    public static void procesarNotas(int[] notas) {
        int suma = 0;
        int max = notas[0];
        int min = notas[0];

        for (int nota : notas) {
            suma += nota;
            if (nota > max) max = nota;
            if (nota < min) min = nota;
        }

        double promedio = (double) suma / notas.length; // Uso de tipo double

        System.out.println("\n--- RESULTADOS ARREGLO 1D ---");
        System.out.println("Nota Máxima: " + max);
        System.out.println("Nota Mínima: " + min);
        System.out.println("Promedio: " + promedio);
    }

    // Método 4: Lectura, impresión y suma de Arreglo Bidimensional (Responsabilidad: Matriz 2D)
    public static void procesarMatriz(Scanner entrada, int filas, int columnas) {
        int[][] matriz = new int[filas][columnas];
        int sumaTotal = 0;

        System.out.println("\n--- INGRESO DE DATOS MATRIZ 2D ---");
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                matriz[i][j] = leerEnteroValido(entrada, "Elemento [" + i + "][" + j + "] (1-10): ", 1, 10);
                sumaTotal += matriz[i][j];
            }
        }

        System.out.println("\n--- CONTENIDO DE LA MATRIZ ---");
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }
        System.out.println("Suma total de elementos en la matriz: " + sumaTotal);
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        // Declaración de variables primitivas (int, double, char, boolean)
        int cantidadNotas = 3;
        char seccion = 'B'; 
        boolean sistemaActivo = true; 

        // Comentario de una línea: Flujo principal del programa
        if (sistemaActivo) {
            System.out.println("=== SISTEMA DE CALIFICACIONES Y MATRIZ (Sección " + seccion + ") ===");

            // 1. Probar Arreglo 1D
            int[] misNotas = solicitarNotas(entrada, cantidadNotas);
            procesarNotas(misNotas);

            // 2. Probar Arreglo 2D (Matriz 2x2)
            procesarMatriz(entrada, 2, 2);
        }

        entrada.close();
    }
}