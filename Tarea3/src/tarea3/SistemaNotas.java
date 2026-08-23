package tarea3;

import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;
import java.io.FileReader;
import java.io.BufferedReader;

public class SistemaNotas {
    
    static final int MAX = 100;
    
    static String[] nombres = new String[MAX];
    static double[] notas = new double[MAX];
    static int cantidad = 0; //estudiantes guardados
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int opcion;
        
        do {
            System.out.println("===== SISTEMA DE NOTAS =====");
            System.out.println("1. Agregar estudiante");
            System.out.println("2. Mostrar estudiantes (ordenados por nota)");
            System.out.println("3. Calcular promedio del grupo");
            System.out.println("4. Guardar datos en archivo");
            System.out.println("5. Cargar datos desde archivo");
            System.out.println("6. Salir");
            System.out.println("Seleccione una opción: ");
            
            opcion = sc.nextInt();
            sc.nextLine();
            
            switch (opcion) {
                case 1:
                   agregarEstudiante(sc);
                   break;
                case 2:
                   mostrarOrdenado();
                    break;
                case 3:
                    calcularPromedio();
                    break;
                case 4:
                    guardarArchivo();
                    break;
                case 5:
                    cargarArchivo();
                    break;
                case 6:
                    System.out.println("Hasta luego. ");
                    break;
                default:
                    System.out.println("Opción inválida");
            }
        } while (opcion != 6);
        sc.close();
    }
    
    public static void agregarEstudiante(Scanner sc) {
        if (cantidad >= MAX) {
            System.out.println("No se pueden agregar más estudiantes, el sistema está lleno");
            return;
        }
        System.out.println("Ingrese el nombre del estudiante: ");
        String nombre = sc.nextLine();
        
        System.out.println("Ingrese la nota (0-100): ");
        String textoNota = sc.nextLine();
        
        try {
            double nota = Double.parseDouble(textoNota);
            if (nota < 0 || nota > 100) {
                System.out.println("Error: la nota debe estar entre 0 y 100. No se agregó el estudiante.");
                return;
            }
            nombres[cantidad] = nombre;
            notas[cantidad] = nota;
            cantidad++;
            
            System.out.println("Estudiante agregado correctamente");
        } catch (NumberFormatException e) {
            System.out.println("Error: debe ingresar un número válido");
        }
    }
    
    public static void mostrarOrdenado() {
        if (cantidad == 0) {
            System.out.println("No hay estudiantes registrados");
            return;
        }
        
        for (int i = 0; i < cantidad -1; i++) {
            for (int j = 0; j < cantidad -1 -i; j++) {
                if (notas[j] < notas[j + 1]) {
                    double tempNota = notas[j];
                    notas[j] = notas[j +1];
                    notas[j + 1] = tempNota;
                    
                    String tempNombre = nombres[j];
                    nombres[j] = nombres[j + 1];
                    nombres[j + 1] = tempNombre;
                }
            }
        }
        for (int i = 0; i < cantidad; i++) {
            System.out.println((i + 1) + ". " + nombres[i] + " - " + notas[i]);
        }
    }
    
    public static void calcularPromedio() {
        if (cantidad == 0) {
            System.out.println("No hay estudiantes registrados");
            return;
        }
        
        double suma = sumaRecursiva(notas, cantidad - 1);
        double promedio = suma / cantidad;
        int promedioEntero = (int) (promedio * 100);
        double promedioRedondeado = promedioEntero / 100.0;
        System.out.println("El promedio del grupo es: " + promedioRedondeado);
    }
    
    public static double sumaRecursiva(double[] arreglo, int indice) {
        if (indice < 0) {
            return 0;
        }
        return arreglo[indice] + sumaRecursiva(arreglo, indice - 1);
    }
    
    public static void guardarArchivo() {
        try {
            FileWriter fw = new FileWriter("notas.txt");
            for (int i = 0; i < cantidad; i++) {
                fw.write(nombres[i] + "," + notas[i]);
                fw.write("\n");
            }
            
            fw.close();
            System.out.println("Datos guardados exitosamente en notas.txt");
        } catch (IOException e) {
            System.out.println("Error al guardar el archivo");
        }
    }
    
    public static void cargarArchivo() {
        try {
            BufferedReader br = new BufferedReader(new FileReader("notas.txt"));
            cantidad = 0;
            
            String linea = br.readLine();
            while (linea !=null) {
                String[] partes = linea.split(",");
                String nombre = partes[0];
                double nota = Double.parseDouble(partes[1]);
                
                nombres[cantidad] = nombre;
                notas[cantidad] = nota;
                cantidad++;
                linea = br.readLine();
            }
            br.close();
            System.out.println("Se cargaron " + cantidad + " estudiantes en el archivo.");
        } catch (IOException e) {
            System.out.println("El archivo notas.txt no existe aún.");
        }
    }
    
}
