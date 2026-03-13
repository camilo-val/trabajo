package com.atuendos.model;

import com.atuendos.composite.ItemAlquiler;

import java.time.LocalDate;

public class ServicioAlquiler {
    private final int numero;
    private final LocalDate fechaSolicitud;
    private final LocalDate fechaAlquiler;
    private final Empleado empleado;
    private final Cliente cliente;
    private final ItemAlquiler detalle;

    public ServicioAlquiler(int numero, LocalDate fechaSolicitud, LocalDate fechaAlquiler, Empleado empleado, Cliente cliente, ItemAlquiler detalle) {
        this.numero = numero;
        this.fechaSolicitud = fechaSolicitud;
        this.fechaAlquiler = fechaAlquiler;
        this.empleado = empleado;
        this.cliente = cliente;
        this.detalle = detalle;
    }

    public int getNumero() { return numero; }
    public LocalDate getFechaSolicitud() { return fechaSolicitud; }
    public LocalDate getFechaAlquiler() { return fechaAlquiler; }
    public Empleado getEmpleado() { return empleado; }
    public Cliente getCliente() { return cliente; }
    public ItemAlquiler getDetalle() { return detalle; }
    public double getValorTotal() { return detalle.getValorTotal(); }

    @Override
    public String toString() {
        return "ServicioAlquiler{" +
                "numero=" + numero +
                ", fechaSolicitud=" + fechaSolicitud +
                ", fechaAlquiler=" + fechaAlquiler +
                ", empleado=" + empleado +
                ", cliente=" + cliente +
                ", valorTotal=" + getValorTotal() +
                ", detalle=" + detalle.mostrarDetalle() +
                '}';
    }
}
