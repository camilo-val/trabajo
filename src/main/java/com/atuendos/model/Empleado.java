package com.atuendos.model;

public class Empleado {
    private final String identificacion;
    private final String nombre;
    private final String direccion;
    private final String telefono;
    private final String cargo;

    public Empleado(String identificacion, String nombre, String direccion, String telefono, String cargo) {
        this.identificacion = identificacion;
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
        this.cargo = cargo;
    }

    public String getIdentificacion() { return identificacion; }
    public String getNombre() { return nombre; }
    public String getDireccion() { return direccion; }
    public String getTelefono() { return telefono; }
    public String getCargo() { return cargo; }

    @Override
    public String toString() {
        return "Empleado{" +
                "identificacion='" + identificacion + '\'' +
                ", nombre='" + nombre + '\'' +
                ", direccion='" + direccion + '\'' +
                ", telefono='" + telefono + '\'' +
                ", cargo='" + cargo + '\'' +
                '}';
    }
}
