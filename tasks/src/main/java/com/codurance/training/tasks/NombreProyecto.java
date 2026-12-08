package com.codurance.training.tasks;

import java.util.Objects;

public final class NombreProyecto {
    private final String nombre;

    public NombreProyecto(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del proyecto no puede estar vacio");
        }
        this.nombre = nombre;
    }

    public boolean esIgualA(NombreProyecto otro) {
        return this.nombre.equals(otro.nombre);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        NombreProyecto that = (NombreProyecto) o;
        return Objects.equals(nombre, that.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre);
    }

    @Override
    public String toString() {
        return nombre;
    }
}
