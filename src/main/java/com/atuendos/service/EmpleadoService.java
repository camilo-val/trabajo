package com.atuendos.service;

import com.atuendos.dao.EmpleadoDao;
import com.atuendos.exception.AppException;
import com.atuendos.exception.ValidationException;
import com.atuendos.model.Empleado;

public class EmpleadoService {
    private final EmpleadoDao empleadoDao;

    public EmpleadoService(EmpleadoDao empleadoDao) {
        this.empleadoDao = empleadoDao;
    }

    public void registrar(Empleado empleado) throws AppException {
        if (empleado.getIdentificacion().isBlank() || empleado.getNombre().isBlank()) {
            throw new ValidationException("La identificación y el nombre del empleado son obligatorios.");
        }
        if (empleadoDao.findById(empleado.getIdentificacion()) != null) {
            throw new ValidationException("Ya existe un empleado con esa identificación.");
        }
        empleadoDao.save(empleado);
    }

    public Empleado buscar(String identificacion) throws AppException {
        return empleadoDao.findById(identificacion);
    }
}
