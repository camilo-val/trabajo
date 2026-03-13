package com.atuendos.composite;

import com.atuendos.model.Prenda;
import java.util.List;

public class PrendaItem implements ItemAlquiler {
    private final Prenda prenda;

    public PrendaItem(Prenda prenda) {
        this.prenda = prenda;
    }

    @Override
    public double getValorTotal() { return prenda.getValorAlquiler(); }

    @Override
    public String mostrarDetalle() { return prenda.toString(); }

    @Override
    public List<Prenda> obtenerPrendas() { return List.of(prenda); }
}
