package com.atuendos.service;

import com.atuendos.dao.ClienteDao;
import com.atuendos.exception.AppException;
import com.atuendos.exception.ValidationException;
import com.atuendos.model.Cliente;

public class ClienteService {
    private final ClienteDao clienteDao;

    public ClienteService(ClienteDao clienteDao) {
        this.clienteDao = clienteDao;
    }

    public void registrar(Cliente cliente) throws AppException {
        if (cliente.getIdentificacion().isBlank() || cliente.getNombre().isBlank()) {
            throw new ValidationException("La identificación y el nombre del cliente son obligatorios.");
        }
        if (clienteDao.findById(cliente.getIdentificacion()) != null) {
            throw new ValidationException("Ya existe un cliente con esa identificación.");
        }
        clienteDao.save(cliente);
    }

    public Cliente buscar(String identificacion) throws AppException {
        return clienteDao.findById(identificacion);
    }
}
