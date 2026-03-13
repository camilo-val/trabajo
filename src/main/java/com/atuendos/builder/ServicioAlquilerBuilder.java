package com.atuendos.builder;

import com.atuendos.composite.ItemAlquiler;
import com.atuendos.model.Cliente;
import com.atuendos.model.Empleado;
import com.atuendos.model.ServicioAlquiler;

import java.time.LocalDate;

public class ServicioAlquilerBuilder {
    private int numero;
    private LocalDate fechaSolicitud;
    private LocalDate fechaAlquiler;
    private Empleado empleado;
    private Cliente cliente;
    private ItemAlquiler detalle;

    public ServicioAlquilerBuilder numero(int numero) { this.numero = numero; return this; }
    public ServicioAlquilerBuilder fechaSolicitud(LocalDate fechaSolicitud) { this.fechaSolicitud = fechaSolicitud; return this; }
    public ServicioAlquilerBuilder fechaAlquiler(LocalDate fechaAlquiler) { this.fechaAlquiler = fechaAlquiler; return this; }
    public ServicioAlquilerBuilder empleado(Empleado empleado) { this.empleado = empleado; return this; }
    public ServicioAlquilerBuilder cliente(Cliente cliente) { this.cliente = cliente; return this; }
    public ServicioAlquilerBuilder detalle(ItemAlquiler detalle) { this.detalle = detalle; return this; }

    public ServicioAlquiler build() {
        return new ServicioAlquiler(numero, fechaSolicitud, fechaAlquiler, empleado, cliente, detalle);
    }
}
