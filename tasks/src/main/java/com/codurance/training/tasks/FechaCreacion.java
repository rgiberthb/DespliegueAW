package com.codurance.training.tasks;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

public final class FechaCreacion {
    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    private final LocalDate fecha;

    public FechaCreacion(LocalDate fecha) {
        if (fecha == null) {
            throw new IllegalArgumentException("La fecha de creacion no puede ser nula");
        }
        this.fecha = fecha;
    }

    public static FechaCreacion hoy() {
        return new FechaCreacion(LocalDate.now());
    }

    public boolean esIgualA(FechaCreacion otra) {
        return this.fecha.equals(otra.fecha);
    }

    public boolean esAnteriorA(FechaCreacion otra) {
        return this.fecha.isBefore(otra.fecha);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        FechaCreacion that = (FechaCreacion) o;
        return Objects.equals(fecha, that.fecha);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fecha);
    }

    @Override
    public String toString() {
        return fecha.format(FORMATO);
    }
}
