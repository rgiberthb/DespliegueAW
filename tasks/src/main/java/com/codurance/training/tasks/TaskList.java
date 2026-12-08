package com.codurance.training.tasks;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class TaskList {
    private static final String QUIT = "quit";

    private final List<Proyecto> proyectos = new ArrayList<>();
    private final BufferedReader in;
    private final PrintWriter out;
    private long ultimoIdNumerico = 0;

    public static void main(String[] args) throws Exception {
        new TaskList().run();
    }

    public TaskList() {
        this.in = new BufferedReader(new InputStreamReader(System.in));
        this.out = new PrintWriter(System.out);
    }

    public TaskList(BufferedReader in, PrintWriter out) {
        this.in = in;
        this.out = out;
    }

    public void run() {
        while (true) {
            out.print("> ");
            out.flush();
            String command;
            try {
                command = in.readLine();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            if (command == null || command.equals(QUIT)) {
                break;
            }
            execute(command);
        }
    }

    private void execute(String commandLine) {
        String[] commandRest = commandLine.split(" ", 2);
        String command = commandRest[0];
        switch (command) {
            case "show":
                viewByProject();
                break;
            case "add":
                if (commandRest.length > 1) {
                    add(commandRest[1]);
                }
                break;
            case "check":
                if (commandRest.length > 1) {
                    check(commandRest[1]);
                }
                break;
            case "uncheck":
                if (commandRest.length > 1) {
                    uncheck(commandRest[1]);
                }
                break;
            case "deadline":
                if (commandRest.length > 1) {
                    deadline(commandRest[1]);
                }
                break;
            case "today":
                today();
                break;
            case "delete":
                if (commandRest.length > 1) {
                    delete(commandRest[1]);
                }
                break;
            case "view":
                if (commandRest.length > 1) {
                    view(commandRest[1]);
                }
                break;
            case "help":
                help();
                break;
            default:
                error(command);
                break;
        }
    }

    private void add(String commandLine) {
        String[] subcommandRest = commandLine.split(" ", 2);
        String subcommand = subcommandRest[0];
        if (subcommand.equals("project")) {
            if (subcommandRest.length > 1) {
                addProject(subcommandRest[1]);
            }
        } else if (subcommand.equals("task")) {
            if (subcommandRest.length > 1) {
                addTask(subcommandRest[1]);
            }
        }
    }

    private void addProject(String name) {
        NombreProyecto nombre = new NombreProyecto(name);
        for (Proyecto p : proyectos) {
            if (p.tieneNombre(nombre)) {
                out.println("El proyecto ya existe.");
                return;
            }
        }
        proyectos.add(new Proyecto(nombre));
    }

    private void addTask(String resto) {
        String[] partes = resto.split(" ", 2);
        if (partes.length < 2) {
            out.println("Uso: add task <proyecto> <descripcion> o add task <proyecto> <id> <descripcion>");
            return;
        }

        NombreProyecto nombreProyecto = new NombreProyecto(partes[0]);
        Proyecto proyecto = buscarProyecto(nombreProyecto);
        if (proyecto == null) {
            out.printf("Could not find a project with the name \"%s\".%n", nombreProyecto);
            return;
        }

        String restoDespuesProyecto = partes[1];
        String[] posibles = restoDespuesProyecto.split(" ", 2);

        Identificador id;
        Descripcion descripcion;

        if (posibles.length == 2) {
            try {
                id = new Identificador(posibles[0]);
                if (buscarTareaEnTodos(id) != null) {
                    out.printf("Ya existe una tarea con el identificador \"%s\".%n", id);
                    return;
                }
                descripcion = new Descripcion(posibles[1]);
            } catch (IllegalArgumentException e) {
                out.println(e.getMessage());
                return;
            }
        } else {
            id = generarSiguienteId();
            descripcion = new Descripcion(restoDespuesProyecto);
        }

        proyecto.agregarTarea(new Tarea(id, descripcion));
    }

    private Identificador generarSiguienteId() {
        ultimoIdNumerico++;
        return new Identificador(String.valueOf(ultimoIdNumerico));
    }

    private void check(String idString) {
        setDone(idString, true);
    }

    private void uncheck(String idString) {
        setDone(idString, false);
    }

    private void setDone(String idString, boolean done) {
        Identificador id;
        try {
            id = new Identificador(idString);
        } catch (IllegalArgumentException e) {
            out.println(e.getMessage());
            return;
        }
        Tarea tarea = buscarTareaEnTodos(id);
        if (tarea == null) {
            out.printf("Could not find a task with an ID of %s.%n", id);
            return;
        }
        if (done) {
            tarea.marcarComoCompletada();
        } else {
            tarea.marcarComoPendiente();
        }
    }

    private void deadline(String resto) {
        String[] partes = resto.split(" ", 2);
        if (partes.length < 2) {
            out.println("Uso: deadline <ID> <fecha yyyy-MM-dd>");
            return;
        }
        Identificador id;
        try {
            id = new Identificador(partes[0]);
        } catch (IllegalArgumentException e) {
            out.println(e.getMessage());
            return;
        }
        FechaLimite fecha;
        try {
            fecha = FechaLimite.desdeTexto(partes[1]);
        } catch (IllegalArgumentException e) {
            out.println(e.getMessage());
            return;
        }
        Tarea tarea = buscarTareaEnTodos(id);
        if (tarea == null) {
            out.printf("Could not find a task with an ID of %s.%n", id);
            return;
        }
        tarea.asignarFechaLimite(fecha);
    }

    private void today() {
        boolean hay = false;
        for (Proyecto proyecto : proyectos) {
            for (Tarea tarea : proyecto.obtenerTareas()) {
                if (tarea.estaPendiente() && tarea.tieneFechaLimiteHoy()) {
                    if (!hay) {
                        out.println("Tareas para hoy:");
                        hay = true;
                    }
                    out.printf("    [%c] %s: %s%n",
                            tarea.estaCompletada() ? 'x' : ' ',
                            tarea.obtenerIdentificador(),
                            tarea.obtenerDescripcion());
                }
            }
        }
        if (!hay) {
            out.println("No hay tareas pendientes para hoy.");
        }
    }

    private void delete(String idString) {
        Identificador id;
        try {
            id = new Identificador(idString);
        } catch (IllegalArgumentException e) {
            out.println(e.getMessage());
            return;
        }
        for (Proyecto proyecto : proyectos) {
            Tarea tarea = proyecto.buscarTarea(id);
            if (tarea != null) {
                proyecto.eliminarTarea(id);
                return;
            }
        }
        out.printf("Could not find a task with an ID of %s.%n", id);
    }

    private void view(String resto) {
        String[] partes = resto.split(" ", 2);
        if (partes.length < 2 || !partes[0].equals("by")) {
            out.println("Uso: view by project | view by deadline | view by date");
            return;
        }
        String criterio = partes[1];
        switch (criterio) {
            case "project":
                viewByProject();
                break;
            case "deadline":
                viewByDeadline();
                break;
            case "date":
                viewByDate();
                break;
            default:
                out.println("Uso: view by project | view by deadline | view by date");
                break;
        }
    }

    private void viewByProject() {
        for (Proyecto proyecto : proyectos) {
            out.println(proyecto.obtenerNombre());
            for (Tarea tarea : proyecto.obtenerTareas()) {
                out.printf("    [%c] %s: %s%n",
                        tarea.estaCompletada() ? 'x' : ' ',
                        tarea.obtenerIdentificador(),
                        tarea.obtenerDescripcion());
            }
            out.println();
        }
    }

    private void viewByDeadline() {
        Map<String, List<Tarea>> grupos = new LinkedHashMap<>();
        List<Tarea> sinFecha = new ArrayList<>();

        for (Proyecto proyecto : proyectos) {
            for (Tarea tarea : proyecto.obtenerTareas()) {
                if (tarea.tieneFechaLimite()) {
                    String clave = tarea.obtenerFechaLimite().toString();
                    grupos.computeIfAbsent(clave, k -> new ArrayList<>()).add(tarea);
                } else {
                    sinFecha.add(tarea);
                }
            }
        }

        List<String> fechasOrdenadas = new ArrayList<>(grupos.keySet());
        fechasOrdenadas.sort(Comparator.naturalOrder());

        for (String fecha : fechasOrdenadas) {
            out.println(fecha);
            for (Tarea tarea : grupos.get(fecha)) {
                out.printf("    [%c] %s: %s%n",
                        tarea.estaCompletada() ? 'x' : ' ',
                        tarea.obtenerIdentificador(),
                        tarea.obtenerDescripcion());
            }
            out.println();
        }

        if (!sinFecha.isEmpty()) {
            out.println("Sin fecha limite");
            for (Tarea tarea : sinFecha) {
                out.printf("    [%c] %s: %s%n",
                        tarea.estaCompletada() ? 'x' : ' ',
                        tarea.obtenerIdentificador(),
                        tarea.obtenerDescripcion());
            }
            out.println();
        }
    }

    private void viewByDate() {
        Map<String, List<Tarea>> grupos = new LinkedHashMap<>();

        for (Proyecto proyecto : proyectos) {
            for (Tarea tarea : proyecto.obtenerTareas()) {
                String clave = tarea.obtenerFechaCreacion().toString();
                grupos.computeIfAbsent(clave, k -> new ArrayList<>()).add(tarea);
            }
        }

        List<String> fechasOrdenadas = new ArrayList<>(grupos.keySet());
        fechasOrdenadas.sort(Comparator.naturalOrder());

        for (String fecha : fechasOrdenadas) {
            out.println(fecha);
            for (Tarea tarea : grupos.get(fecha)) {
                out.printf("    [%c] %s: %s%n",
                        tarea.estaCompletada() ? 'x' : ' ',
                        tarea.obtenerIdentificador(),
                        tarea.obtenerDescripcion());
            }
            out.println();
        }
    }

    private Proyecto buscarProyecto(NombreProyecto nombre) {
        for (Proyecto p : proyectos) {
            if (p.tieneNombre(nombre)) {
                return p;
            }
        }
        return null;
    }

    private Tarea buscarTareaEnTodos(Identificador id) {
        for (Proyecto p : proyectos) {
            Tarea t = p.buscarTarea(id);
            if (t != null) {
                return t;
            }
        }
        return null;
    }

    private void help() {
        out.println("Commands:");
        out.println("  show");
        out.println("  add project <project name>");
        out.println("  add task <project name> <task description>");
        out.println("  add task <project name> <id> <task description>");
        out.println("  check <task ID>");
        out.println("  uncheck <task ID>");
        out.println("  deadline <task ID> <yyyy-MM-dd>");
        out.println("  today");
        out.println("  delete <task ID>");
        out.println("  view by project");
        out.println("  view by deadline");
        out.println("  view by date");
        out.println("  help");
        out.println();
    }

    private void error(String command) {
        out.printf("I don't know what the command \"%s\" is.%n", command);
    }
}
