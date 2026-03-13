package com.atuendos.model;

import com.atuendos.model.enums.TipoPrenda;

public abstract class Prenda {
    private final String referencia;
    private final String color;
    private final String marca;
    private final String talla;
    private final double valorAlquiler;

    protected Prenda(String referencia, String color, String marca, String talla, double valorAlquiler) {
        this.referencia = referencia;
        this.color = color;
        this.marca = marca;
        this.talla = talla;
        this.valorAlquiler = valorAlquiler;
    }

    public String getReferencia() { return referencia; }
    public String getColor() { return color; }
    public String getMarca() { return marca; }
    public String getTalla() { return talla; }
    public double getValorAlquiler() { return valorAlquiler; }

    public abstract TipoPrenda getTipoPrenda();
    public abstract String getDescripcionTipo();

    @Override
    public String toString() {
        return "Prenda{" +
                "referencia='" + referencia + '\'' +
                ", tipo='" + getDescripcionTipo() + '\'' +
                ", color='" + color + '\'' +
                ", marca='" + marca + '\'' +
                ", talla='" + talla + '\'' +
                ", valorAlquiler=" + valorAlquiler +
                '}';
    }
}
