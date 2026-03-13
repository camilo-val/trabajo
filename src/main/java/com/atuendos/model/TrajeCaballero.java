package com.atuendos.model;

import com.atuendos.model.enums.AccesorioCaballero;
import com.atuendos.model.enums.TipoPrenda;
import com.atuendos.model.enums.TipoTraje;

public class TrajeCaballero extends Prenda {
    private final TipoTraje tipoTraje;
    private final AccesorioCaballero accesorio;

    public TrajeCaballero(String referencia, String color, String marca, String talla, double valorAlquiler, TipoTraje tipoTraje, AccesorioCaballero accesorio) {
        super(referencia, color, marca, talla, valorAlquiler);
        this.tipoTraje = tipoTraje;
        this.accesorio = accesorio;
    }

    public TipoTraje getTipoTraje() { return tipoTraje; }
    public AccesorioCaballero getAccesorio() { return accesorio; }

    @Override
    public TipoPrenda getTipoPrenda() { return TipoPrenda.TRAJE_CABALLERO; }

    @Override
    public String getDescripcionTipo() { return "Traje Caballero"; }

    @Override
    public String toString() {
        return super.toString() + ", tipoTraje=" + tipoTraje + ", accesorio=" + accesorio;
    }
}
