package com.atuendos.model;

import com.atuendos.model.enums.TipoPrenda;

public class VestidoDama extends Prenda {
    private final boolean pedreria;
    private final boolean largo;
    private final int cantidadPiezas;

    public VestidoDama(String referencia, String color, String marca, String talla, double valorAlquiler, boolean pedreria, boolean largo, int cantidadPiezas) {
        super(referencia, color, marca, talla, valorAlquiler);
        this.pedreria = pedreria;
        this.largo = largo;
        this.cantidadPiezas = cantidadPiezas;
    }

    public boolean isPedreria() { return pedreria; }
    public boolean isLargo() { return largo; }
    public int getCantidadPiezas() { return cantidadPiezas; }

    @Override
    public TipoPrenda getTipoPrenda() { return TipoPrenda.VESTIDO_DAMA; }

    @Override
    public String getDescripcionTipo() { return "Vestido Dama"; }

    @Override
    public String toString() {
        return super.toString() + ", pedreria=" + pedreria + ", largo=" + largo + ", cantidadPiezas=" + cantidadPiezas;
    }
}
