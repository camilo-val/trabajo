package com.atuendos.composite;

import com.atuendos.model.Prenda;
import java.util.List;

public interface ItemAlquiler {
    double getValorTotal();
    String mostrarDetalle();
    List<Prenda> obtenerPrendas();
}
