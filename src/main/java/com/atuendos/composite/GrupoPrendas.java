package com.atuendos.composite;

import com.atuendos.model.Prenda;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class GrupoPrendas implements ItemAlquiler {
    private final List<ItemAlquiler> items = new ArrayList<>();

    public void agregar(ItemAlquiler item) {
        items.add(item);
    }

    @Override
    public double getValorTotal() {
        return items.stream().mapToDouble(ItemAlquiler::getValorTotal).sum();
    }

    @Override
    public String mostrarDetalle() {
        return items.stream().map(ItemAlquiler::mostrarDetalle).collect(Collectors.joining(" | "));
    }

    @Override
    public List<Prenda> obtenerPrendas() {
        List<Prenda> prendas = new ArrayList<>();
        for (ItemAlquiler item : items) {
            prendas.addAll(item.obtenerPrendas());
        }
        return prendas;
    }
}
