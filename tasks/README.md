# Task List

Aplicación de consola para gestionar tareas y proyectos.

## Cómo ejecutar

```bash
./run
```

O con Maven:

```bash
mvn package appassembler:assemble
sh ./target/appassembler/bin/task-list
```

## Tests

```bash
mvn test
```

## Qué se ha hecho

Se ha refactorizado el código original para quitar la obsesión por los tipos primitivos e ir introduciendo un pequeño modelo de dominio.

### Objetos de valor

- **Identificador**: el id de la tarea. Solo permite letras, números, guiones y guiones bajos.
- **Descripcion**: el texto de la tarea.
- **NombreProyecto**: nombre del proyecto.
- **FechaLimite**: fecha límite en formato yyyy-MM-dd. Tiene un método para saber si es hoy.
- **FechaCreacion**: se guarda automáticamente al crear la tarea.

### Entidades

- **Tarea**: tiene identificador, descripción, fecha de creación, fecha límite (opcional) y si está completada o no. La lógica de marcar, poner deadline, etc. está aquí.
- **Proyecto**: agrupa las tareas.

### Infraestructura

La clase `TaskList` es la que habla con la consola. Se encarga de leer los comandos, convertir los strings a objetos del dominio y mostrar los resultados. El dominio no usa tipos primitivos en los métodos públicos.

## Comandos disponibles

- `add project <nombre>`
- `add task <proyecto> <descripcion>` (id automático)
- `add task <proyecto> <id> <descripcion>` (id personalizado)
- `check <id>` / `uncheck <id>`
- `deadline <id> <yyyy-MM-dd>`
- `today`
- `delete <id>`
- `show` o `view by project`
- `view by deadline`
- `view by date`
- `help`
- `quit`
