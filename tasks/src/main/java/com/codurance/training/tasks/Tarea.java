package com.codurance.training.tasks;

public final class Tarea {
    private final Identificador identificador;
    private final Descripcion descripcion;
    private final FechaCreacion fechaCreacion;
    private FechaLimite fechaLimite;
    private boolean completada;

    public Tarea(Identificador identificador, Descripcion descripcion) {
        this.identificador = identificador;
        this.descripcion = descripcion;
        this.fechaCreacion = FechaCreacion.hoy();
        this.fechaLimite = null;
        this.completada = false;
    }

    public boolean tieneIdentificador(Identificador id) {
        return this.identificador.esIgualA(id);
    }

    public void marcarComoCompletada() {
        this.completada = true;
    }

    public void marcarComoPendiente() {
        this.completada = false;
    }

    public void asignarFechaLimite(FechaLimite fecha) {
        this.fechaLimite = fecha;
    }

    public boolean estaCompletada() {
        return completada;
    }

    public boolean estaPendiente() {
        return !completada;
    }

    public boolean tieneFechaLimiteHoy() {
        return fechaLimite != null && fechaLimite.esHoy();
    }

    public boolean tieneFechaLimite() {
        return fechaLimite != null;
    }

    public FechaLimite obtenerFechaLimite() {
        return fechaLimite;
    }

    public FechaCreacion obtenerFechaCreacion() {
        return fechaCreacion;
    }

    public Identificador obtenerIdentificador() {
        return identificador;
    }

    public Descripcion obtenerDescripcion() {
        return descripcion;
    }
}
