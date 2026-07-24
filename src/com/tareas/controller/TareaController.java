package com.tareas.controller;

import com.tareas.model.Tarea;
import com.tareas.model.TareaDAO;
import com.tareas.view.TareaView;
import java.util.List;

public class TareaController {
    private TareaDAO modelo;
    private TareaView vista;

    public TareaController(TareaDAO modelo, TareaView vista) {
        this.modelo = modelo;
        this.vista = vista;
    }

    public void iniciar() {
        int opcion;
        do {
            opcion = vista.mostrarMenu();
            switch (opcion) {
                case 1:
                    Tarea nuevaTarea = vista.pedirDatosTarea();
                    if (modelo.insertarTarea(nuevaTarea)) {
                        vista.mostrarMensaje("¡Tarea agregada exitosamente!");
                    } else {
                        vista.mostrarMensaje("Error al agregar la tarea.");
                    }
                    break;
                case 2:
                    List<Tarea> lista = modelo.listarTareas();
                    vista.mostrarTareas(lista);
                    break;
                case 3:
                    vista.mostrarMensaje("Saliendo de la aplicación...");
                    break;
                default:
                    vista.mostrarMensaje("Opción no válida.");
            }
        } while (opcion != 3);
    }
}