package com.atuendos.factory;

import com.atuendos.model.Disfraz;
import com.atuendos.model.Prenda;
import com.atuendos.model.TrajeCaballero;
import com.atuendos.model.VestidoDama;
import com.atuendos.model.enums.AccesorioCaballero;
import com.atuendos.model.enums.TipoTraje;

public final class PrendaFactory {
    private PrendaFactory() {
    }

    public static Prenda crearVestidoDama(String referencia, String color, String marca, String talla, double valorAlquiler,
                                          boolean pedreria, boolean largo, int cantidadPiezas) {
        return new VestidoDama(referencia, color, marca, talla, valorAlquiler, pedreria, largo, cantidadPiezas);
    }

    public static Prenda crearTrajeCaballero(String referencia, String color, String marca, String talla, double valorAlquiler,
                                             TipoTraje tipoTraje, AccesorioCaballero accesorio) {
        return new TrajeCaballero(referencia, color, marca, talla, valorAlquiler, tipoTraje, accesorio);
    }

    public static Prenda crearDisfraz(String referencia, String color, String marca, String talla, double valorAlquiler,
                                      String nombreDisfraz) {
        return new Disfraz(referencia, color, marca, talla, valorAlquiler, nombreDisfraz);
    }
}
