package com.codurance.training.tasks;

import org.junit.Test;

import static org.junit.Assert.*;

public class IdentificadorTest {

    @Test
    public void aceptaIdentificadoresAlfanumericos() {
        Identificador identificador = new Identificador("Tarea123");

        assertNotNull(identificador);
    }

    @Test
    public void rechazaIdentificadoresConGuiones() {
        try {
            new Identificador("Tarea-123");
            fail("El identificador no debería aceptar guiones");
        } catch (IllegalArgumentException esperado) {
            assertTrue(true);
        }
    }

    @Test
    public void rechazaIdentificadoresConGuionesBajos() {
        try {
            new Identificador("Tarea_123");
            fail("El identificador no debería aceptar guiones bajos");
        } catch (IllegalArgumentException esperado) {
            assertTrue(true);
        }
    }
}