package com.tareas;

import com.tareas.controller.TareaController;
import com.tareas.model.TareaDAO;
import com.tareas.view.TareaView;

public class Main {
    public static void main(String[] args) {
        TareaDAO modelo = new TareaDAO();
        TareaView vista = new TareaView();
        
        // El controlador une el modelo y la vista
        TareaController controlador = new TareaController(modelo, vista);
        
        // Arrancamos la aplicación
        controlador.iniciar();
    }
}