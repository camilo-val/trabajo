package com.atuendos.model;

import java.time.LocalDateTime;

public class LavanderiaItem {
    private final long id;
    private final Prenda prenda;
    private final boolean prioridad;
    private final boolean enviada;
    private final LocalDateTime fechaRegistro;

    public LavanderiaItem(long id, Prenda prenda, boolean prioridad, boolean enviada, LocalDateTime fechaRegistro) {
        this.id = id;
        this.prenda = prenda;
        this.prioridad = prioridad;
        this.enviada = enviada;
        this.fechaRegistro = fechaRegistro;
    }

    public long getId() { return id; }
    public Prenda getPrenda() { return prenda; }
    public boolean isPrioridad() { return prioridad; }
    public boolean isEnviada() { return enviada; }
    public LocalDateTime getFechaRegistro() { return fechaRegistro; }

    @Override
    public String toString() {
        return "LavanderiaItem{" +
                "id=" + id +
                ", prenda=" + prenda +
                ", prioridad=" + prioridad +
                ", enviada=" + enviada +
                ", fechaRegistro=" + fechaRegistro +
                '}';
    }
}
