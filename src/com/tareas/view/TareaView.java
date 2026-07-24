package com.tareas.view;

import com.tareas.model.Tarea;
import java.util.List;
import java.util.Scanner;

public class TareaView {
    private Scanner scanner = new Scanner(System.in);

    public int mostrarMenu() {
        System.out.println("\n=== GESTOR DE TAREAS ===");
        System.out.println("1. Agregar Tarea");
        System.out.println("2. Ver Tareas");
        System.out.println("3. Salir");
        System.out.print("Selecciona una opción: ");
        return scanner.nextInt();
    }

    public Tarea pedirDatosTarea() {
        scanner.nextLine(); // Limpiar buffer
        System.out.print("Título de la tarea: ");
        String titulo = scanner.nextLine();
        System.out.print("Descripción: ");
        String descripcion = scanner.nextLine();
        
        Tarea nueva = new Tarea();
        nueva.setTitulo(titulo);
        nueva.setDescripcion(descripcion);
        return nueva;
    }

    public void mostrarTareas(List<Tarea> tareas) {
        if (tareas.isEmpty()) {
            System.out.println("No hay tareas pendientes.");
            return;
        }
        System.out.println("\n--- LISTA DE TAREAS ---");
        for (Tarea t : tareas) {
            String estado = t.isCompletada() ? "[Completada]" : "[Pendiente]";
            System.out.printf("ID: %d | %s: %s - %s\n", t.getId(), estado, t.getTitulo(), t.getDescripcion());
        }
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }
}