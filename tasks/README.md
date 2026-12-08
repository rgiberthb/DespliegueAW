# Task List

Aplicación de consola para gestionar tareas y proyectos.

## Cómo ejecutar

```bash
./run
```

O si prefieres con Maven:

```bash
mvn package appassembler:assemble
sh ./target/appassembler/bin/task-list
```

## Tests

```bash
mvn test
```

## Qué se ha hecho

He refactorizado poco a poco el código original para reducir el uso de tipos primitivos y utilizar objetos que representan conceptos del dominio.

### Objetos de valor

- **Identificador**: el ID de la tarea. Solo admite letras y números.
- **Descripcion**: representa el texto de la tarea.
- **NombreProyecto**: representa el nombre del proyecto.
- **FechaLimite**: representa la fecha límite en formato yyyy-MM-dd. Permite comprobar si coincide con el día actual.
- **FechaCreacion**: representa la fecha en la que se crea una tarea.

### Entidades

- **Tarea**: tiene identificador, descripción, fecha de creación, fecha límite opcional y estado de finalización. Contiene la lógica para marcarla como completada o pendiente y asignarle una fecha límite.
- **Proyecto**: agrupa las tareas y permite añadirlas, buscarlas y eliminarlas.

### Infraestructura

`TaskList` se encarga de gestionar los comandos de consola, leer las entradas del usuario y mostrar los resultados. También coordina las operaciones entre proyectos y tareas, convirtiendo los datos introducidos en los objetos correspondientes del dominio.

Las entidades y los objetos de valor concentran los datos y comportamientos relacionados con las tareas y los proyectos.

## Comandos disponibles

- `add project <nombre>`
- `add task <proyecto> <descripcion>` (ID automático)
- `add task <proyecto> <id> <descripcion>` (ID personalizado)
- `check <id>` / `uncheck <id>`
- `deadline <id> <yyyy-MM-dd>`
- `today`
- `delete <id>`
- `show` o `view by project`
- `view by deadline`
- `view by date`
- `help`
- `quit`
