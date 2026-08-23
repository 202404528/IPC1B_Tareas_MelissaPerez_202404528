package tarea3;

import java.util.Scanner;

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
                   
                   break;
                case 2:
                   
                    break;
                case 3:
                    
                    break;
                case 4:
                    
                    break;
                case 5:
                    
                    break;
                case 6:
                    System.out.println("Nos vemos. ");
                    break;
                default:
                    System.out.println("Opción inválida");
            }
        } while (opcion != 6);
        sc.close();
    }
    
}
