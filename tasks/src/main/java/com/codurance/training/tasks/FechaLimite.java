package com.codurance.training.tasks;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Objects;

public final class FechaLimite {
    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    private final LocalDate fecha;

    public FechaLimite(LocalDate fecha) {
        if (fecha == null) {
            throw new IllegalArgumentException("La fecha limite no puede ser nula");
        }
        this.fecha = fecha;
    }

    public static FechaLimite desdeTexto(String texto) {
        try {
            return new FechaLimite(LocalDate.parse(texto, FORMATO));
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Formato de fecha invalido. Use yyyy-MM-dd");
        }
    }

    public static FechaLimite hoy() {
        return new FechaLimite(LocalDate.now());
    }

    public boolean esHoy() {
        return fecha.equals(LocalDate.now());
    }

    public boolean esIgualA(FechaLimite otra) {
        return this.fecha.equals(otra.fecha);
    }

    public boolean esAnteriorA(FechaLimite otra) {
        return this.fecha.isBefore(otra.fecha);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        FechaLimite that = (FechaLimite) o;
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
