package com.codurance.training.tasks;

import java.util.Objects;

public final class Identificador {
    private final String valor;

    public Identificador(String valor) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException("El identificador no puede estar vacio");
        }
        if (!valor.matches("[a-zA-Z0-9_-]+")) {
            throw new IllegalArgumentException("El identificador solo puede contener letras, numeros, guiones y guiones bajos");
        }
        this.valor = valor;
    }

    public boolean esIgualA(Identificador otro) {
        return this.valor.equals(otro.valor);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Identificador that = (Identificador) o;
        return Objects.equals(valor, that.valor);
    }

    @Override
    public int hashCode() {
        return Objects.hash(valor);
    }

    @Override
    public String toString() {
        return valor;
    }
}
