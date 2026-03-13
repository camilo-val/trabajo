package com.atuendos.service;

import com.atuendos.builder.ServicioAlquilerBuilder;
import com.atuendos.composite.GrupoPrendas;
import com.atuendos.composite.PrendaItem;
import com.atuendos.dao.ServicioAlquilerDao;
import com.atuendos.exception.AppException;
import com.atuendos.exception.ValidationException;
import com.atuendos.model.Cliente;
import com.atuendos.model.Empleado;
import com.atuendos.model.Prenda;
import com.atuendos.model.ServicioAlquiler;

import java.time.LocalDate;
import java.util.List;

public class ServicioAlquilerService {
    private final ClienteService clienteService;
    private final EmpleadoService empleadoService;
    private final PrendaService prendaService;
    private final ServicioAlquilerDao servicioAlquilerDao;

    public ServicioAlquilerService(ClienteService clienteService, EmpleadoService empleadoService, PrendaService prendaService, ServicioAlquilerDao servicioAlquilerDao) {
        this.clienteService = clienteService;
        this.empleadoService = empleadoService;
        this.prendaService = prendaService;
        this.servicioAlquilerDao = servicioAlquilerDao;
    }

    public ServicioAlquiler registrarServicio(String idCliente, String idEmpleado, List<String> referencias, LocalDate fechaAlquiler) throws AppException {
        Cliente cliente = clienteService.buscar(idCliente);
        if (cliente == null) {
            throw new ValidationException("El cliente no está registrado.");
        }

        Empleado empleado = empleadoService.buscar(idEmpleado);
        if (empleado == null) {
            throw new ValidationException("El empleado no está registrado.");
        }

        if (referencias == null || referencias.isEmpty()) {
            throw new ValidationException("Debe ingresar al menos una prenda.");
        }

        GrupoPrendas grupo = new GrupoPrendas();
        for (String referencia : referencias) {
            Prenda prenda = prendaService.buscar(referencia);
            if (prenda == null) {
                throw new ValidationException("La prenda " + referencia + " no está registrada.");
            }
            if (!prendaService.estaDisponibleParaFecha(referencia, fechaAlquiler)) {
                throw new ValidationException("La prenda " + referencia + " no está disponible para la fecha de alquiler.");
            }
            grupo.agregar(new PrendaItem(prenda));
        }

        int numero = servicioAlquilerDao.nextNumero();

        ServicioAlquiler servicio = new ServicioAlquilerBuilder()
                .numero(numero)
                .fechaSolicitud(LocalDate.now())
                .fechaAlquiler(fechaAlquiler)
                .empleado(empleado)
                .cliente(cliente)
                .detalle(grupo)
                .build();

        servicioAlquilerDao.save(servicio);
        return servicio;
    }

    public ServicioAlquiler consultarPorNumero(int numero) throws AppException {
        ServicioAlquiler servicio = servicioAlquilerDao.findByNumero(numero);
        if (servicio == null) {
            throw new ValidationException("No existe un servicio con ese número.");
        }
        return servicio;
    }

    public List<ServicioAlquiler> consultarVigentesPorCliente(String identificacionCliente) throws AppException {
        Cliente cliente = clienteService.buscar(identificacionCliente);
        if (cliente == null) {
            throw new ValidationException("El cliente no está registrado.");
        }
        return servicioAlquilerDao.findVigentesByCliente(identificacionCliente);
    }

    public List<ServicioAlquiler> consultarPorFecha(LocalDate fecha) throws AppException {
        return servicioAlquilerDao.findByFechaAlquiler(fecha);
    }
}
