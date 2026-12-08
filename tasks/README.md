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

He refactorizado poco a poco el código original para dejar de usar tantos String e int y pasar a usar objetos del dominio.

### Objetos de valor
- **Identificador**: el id de la tarea. Solo admite letras, números, guiones y guiones bajos.
- **Descripcion**: el texto de la tarea.
- **NombreProyecto**: el nombre del proyecto.
- **FechaLimite**: la fecha límite en formato yyyy-MM-dd. Tiene un método para saber si es hoy.
- **FechaCreacion**: se guarda sola al crear la tarea.

## Entidades
- **Tarea**: tiene id, descripción, fecha de creación, fecha límite (opcional) y si está hecha o no. Aquí está la lógica de marcar, poner deadline, etc.
- **Proyecto**: simplemente agrupa las tareas.

## Infraestructura
`TaskList` es la que habla con la consola. Lee los comandos, convierte los strings a objetos del dominio y pinta los resultados. El dominio no usa tipos primitivos en los métodos públicos.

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
