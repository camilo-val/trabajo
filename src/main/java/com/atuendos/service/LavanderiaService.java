package com.atuendos.service;

import com.atuendos.adapter.LavanderiaNotifier;
import com.atuendos.dao.LavanderiaDao;
import com.atuendos.exception.AppException;
import com.atuendos.exception.ValidationException;
import com.atuendos.model.LavanderiaItem;
import com.atuendos.model.Prenda;

import java.util.List;

public class LavanderiaService {
    private final PrendaService prendaService;
    private final LavanderiaDao lavanderiaDao;
    private final LavanderiaNotifier lavanderiaNotifier;

    public LavanderiaService(PrendaService prendaService, LavanderiaDao lavanderiaDao, LavanderiaNotifier lavanderiaNotifier) {
        this.prendaService = prendaService;
        this.lavanderiaDao = lavanderiaDao;
        this.lavanderiaNotifier = lavanderiaNotifier;
    }

    public void registrarPrenda(String referencia, boolean prioridad) throws AppException {
        Prenda prenda = prendaService.buscar(referencia);
        if (prenda == null) {
            throw new ValidationException("La prenda no está registrada.");
        }
        lavanderiaDao.registrar(referencia, prioridad);
    }

    public List<LavanderiaItem> listarPendientes() throws AppException {
        return lavanderiaDao.listarPendientes();
    }

    public String enviarTanda(int cantidad) throws AppException {
        if (cantidad <= 0) {
            throw new ValidationException("La cantidad a enviar debe ser mayor que cero.");
        }
        List<LavanderiaItem> enviadas = lavanderiaDao.enviarTanda(cantidad);
        if (enviadas.isEmpty()) {
            return "No hay prendas pendientes para enviar.";
        }
        return lavanderiaNotifier.notificar(enviadas);
    }
}
