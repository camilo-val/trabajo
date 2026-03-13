package com.atuendos.service;

import com.atuendos.dao.PrendaDao;
import com.atuendos.exception.AppException;
import com.atuendos.exception.ValidationException;
import com.atuendos.model.Prenda;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public class PrendaService {
    private final PrendaDao prendaDao;

    public PrendaService(PrendaDao prendaDao) {
        this.prendaDao = prendaDao;
    }

    public void registrar(Prenda prenda) throws AppException {
        if (prenda.getReferencia().isBlank()) {
            throw new ValidationException("La referencia es obligatoria.");
        }
        if (prendaDao.findByReferencia(prenda.getReferencia()) != null) {
            throw new ValidationException("Ya existe una prenda con esa referencia.");
        }
        prendaDao.save(prenda);
    }

    public Prenda buscar(String referencia) throws AppException {
        return prendaDao.findByReferencia(referencia);
    }

    public boolean estaDisponibleParaFecha(String referencia, LocalDate fecha) throws AppException {
        return prendaDao.isAvailableForDate(referencia, fecha);
    }

    public Map<String, List<Prenda>> consultarPorTallaAgrupado(String talla) throws AppException {
        return prendaDao.findByTallaGrouped(talla);
    }
}
