package pack;

import java.util.Scanner;

public class Main { 
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("--- GESTOR DE TAREAS ---");
        System.out.print("Ingresa la descripción de la tarea: ");
        String descripcion = sc.nextLine(); 
        
        System.out.println("\nIngresa la Prioridad:");
        System.out.println("1 = Alta");
        System.out.println("2 = Media");
        System.out.println("3 = Baja"); 
        int nivelPrioridad = sc.nextInt();

        Tarea miTarea = new Tarea(descripcion, nivelPrioridad); 
        
        System.out.println("\n--- TAREA CREADA ---");
        System.out.println(" Descripción: " + miTarea.descripcion);
        System.out.println(" Prioridad Seleccionada (Nivel): " + miTarea.prioridad);
        System.out.println(" ¿Es Urgente?: " + miTarea.esUrgente());
        System.out.println("---------------------------------");
        
        System.out.print("Escribe 1 para marcar como COMPLETA, 2 para INCOMPLETA: ");
        int confirmacion = sc.nextInt();
        
        if (confirmacion == 1) {
            miTarea.marcarComoCompletada();
        }
        
        System.out.println("\n--- REPORTE FINAL ---");
        System.out.println(" Estado Completado: " + miTarea.estaCompletada);
        System.out.println(" ¿Es Urgente ahora?: " + miTarea.esUrgente());
        
        sc.close();
    }
}
