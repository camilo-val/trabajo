package com.atuendos.model;

import com.atuendos.model.enums.TipoPrenda;

public class Disfraz extends Prenda {
    private final String nombreDisfraz;

    public Disfraz(String referencia, String color, String marca, String talla, double valorAlquiler, String nombreDisfraz) {
        super(referencia, color, marca, talla, valorAlquiler);
        this.nombreDisfraz = nombreDisfraz;
    }

    public String getNombreDisfraz() { return nombreDisfraz; }

    @Override
    public TipoPrenda getTipoPrenda() { return TipoPrenda.DISFRAZ; }

    @Override
    public String getDescripcionTipo() { return "Disfraz"; }

    @Override
    public String toString() {
        return super.toString() + ", nombreDisfraz='" + nombreDisfraz + "'";
    }
}
