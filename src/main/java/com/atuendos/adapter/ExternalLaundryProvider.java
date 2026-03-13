package com.atuendos.adapter;

import java.util.List;

public class ExternalLaundryProvider {
    public String sendBatch(List<String> payload) {
        StringBuilder sb = new StringBuilder("Notificación de envío a lavandería:\n");
        for (String line : payload) {
            sb.append(line).append("\n");
        }
        return sb.toString();
    }
}
