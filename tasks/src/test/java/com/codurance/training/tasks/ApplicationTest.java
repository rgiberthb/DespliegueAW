package com.codurance.training.tasks;

import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import org.junit.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;

public final class ApplicationTest {

    private String ejecutar(String... comandos) {
        String entrada = String.join("\n", comandos) + "\nquit\n";
        ByteArrayInputStream in = new ByteArrayInputStream(entrada.getBytes(StandardCharsets.UTF_8));
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        TaskList app = new TaskList(new BufferedReader(new InputStreamReader(in)), new PrintWriter(out, true));
        app.run();
        return out.toString();
    }

    @Test
    public void muestraAyuda() {
        String output = ejecutar("help");
        assertThat(output, containsString("Commands:"));
        assertThat(output, containsString("deadline"));
        assertThat(output, containsString("today"));
        assertThat(output, containsString("delete"));
        assertThat(output, containsString("view by project"));
    }

    @Test
    public void agregaProyectoYTareaYMuestra() {
        String output = ejecutar(
                "add project secretos",
                "add task secretos Comprar_leche",
                "show"
        );
        assertThat(output, containsString("secretos"));
        assertThat(output, containsString("1: Comprar_leche"));
    }

    @Test
    public void agregaTareaConIdPersonalizado() {
        String output = ejecutar(
                "add project casa",
                "add task casa tarea1 Limpiar_casa",
                "show"
        );
        assertThat(output, containsString("tarea1: Limpiar_casa"));
    }

    @Test
    public void asignaDeadlineYToday() {
        String hoy = java.time.LocalDate.now().toString();
        String output = ejecutar(
                "add project trabajo",
                "add task trabajo Revisar_informe",
                "deadline 1 " + hoy,
                "today"
        );
        assertThat(output, containsString("Tareas para hoy:"));
        assertThat(output, containsString("1: Revisar_informe"));
    }

    @Test
    public void eliminaTarea() {
        String output = ejecutar(
                "add project temp",
                "add task temp Borrar_esto",
                "delete 1",
                "show"
        );
        assertThat(output, not(containsString("Borrar_esto")));
    }

    @Test
    public void viewByProjectFunciona() {
        String output = ejecutar(
                "add project alpha",
                "add task alpha Primera",
                "view by project"
        );
        assertThat(output, containsString("alpha"));
        assertThat(output, containsString("1: Primera"));
    }

    @Test
    public void viewByDeadlineAgrupa() {
        String hoy = java.time.LocalDate.now().toString();
        String output = ejecutar(
                "add project p",
                "add task p Una",
                "add task p Dos",
                "deadline 1 " + hoy,
                "view by deadline"
        );
        assertThat(output, containsString(hoy));
        assertThat(output, containsString("Sin fecha limite"));
    }

    @Test
    public void idInvalidoRechazado() {
        String output = ejecutar(
                "add project p",
                "add task p id@malo Descripcion"
        );
        assertThat(output, containsString("identificador"));
    }
}
