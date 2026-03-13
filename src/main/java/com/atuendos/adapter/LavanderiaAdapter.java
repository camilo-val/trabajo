package com.atuendos.adapter;

import com.atuendos.model.LavanderiaItem;

import java.util.ArrayList;
import java.util.List;

public class LavanderiaAdapter implements LavanderiaNotifier {
    private final ExternalLaundryProvider provider;

    public LavanderiaAdapter(ExternalLaundryProvider provider) {
        this.provider = provider;
    }

    @Override
    public String notificar(List<LavanderiaItem> items) {
        List<String> payload = new ArrayList<>();
        for (LavanderiaItem item : items) {
            payload.add("Referencia: " + item.getPrenda().getReferencia() +
                    " | Tipo: " + item.getPrenda().getDescripcionTipo() +
                    " | Prioridad: " + item.isPrioridad());
        }
        return provider.sendBatch(payload);
    }
}
