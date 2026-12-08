package com.codurance.training.tasks;

import java.util.ArrayList;
import java.util.List;

public final class Proyecto {
    private final NombreProyecto nombre;
    private final List<Tarea> tareas;

    public Proyecto(NombreProyecto nombre) {
        this.nombre = nombre;
        this.tareas = new ArrayList<>();
    }

    public boolean tieneNombre(NombreProyecto otro) {
        return this.nombre.esIgualA(otro);
    }

    public void agregarTarea(Tarea tarea) {
        tareas.add(tarea);
    }

    public void eliminarTarea(Identificador id) {
        tareas.removeIf(t -> t.tieneIdentificador(id));
    }

    public Tarea buscarTarea(Identificador id) {
        for (Tarea tarea : tareas) {
            if (tarea.tieneIdentificador(id)) {
                return tarea;
            }
        }
        return null;
    }

    public List<Tarea> obtenerTareas() {
        return new ArrayList<>(tareas);
    }

    public NombreProyecto obtenerNombre() {
        return nombre;
    }

    public boolean estaVacio() {
        return tareas.isEmpty();
    }
}
