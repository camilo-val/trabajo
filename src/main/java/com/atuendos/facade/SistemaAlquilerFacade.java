package com.atuendos.facade;

import com.atuendos.exception.AppException;
import com.atuendos.model.Cliente;
import com.atuendos.model.Empleado;
import com.atuendos.model.LavanderiaItem;
import com.atuendos.model.Prenda;
import com.atuendos.model.ServicioAlquiler;
import com.atuendos.service.ClienteService;
import com.atuendos.service.EmpleadoService;
import com.atuendos.service.LavanderiaService;
import com.atuendos.service.PrendaService;
import com.atuendos.service.ServicioAlquilerService;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public class SistemaAlquilerFacade {
    private final ClienteService clienteService;
    private final EmpleadoService empleadoService;
    private final PrendaService prendaService;
    private final ServicioAlquilerService servicioAlquilerService;
    private final LavanderiaService lavanderiaService;

    public SistemaAlquilerFacade(ClienteService clienteService, EmpleadoService empleadoService, PrendaService prendaService,
                                 ServicioAlquilerService servicioAlquilerService, LavanderiaService lavanderiaService) {
        this.clienteService = clienteService;
        this.empleadoService = empleadoService;
        this.prendaService = prendaService;
        this.servicioAlquilerService = servicioAlquilerService;
        this.lavanderiaService = lavanderiaService;
    }

    public void registrarCliente(Cliente cliente) throws AppException { clienteService.registrar(cliente); }
    public void registrarEmpleado(Empleado empleado) throws AppException { empleadoService.registrar(empleado); }
    public void registrarPrenda(Prenda prenda) throws AppException { prendaService.registrar(prenda); }
    public ServicioAlquiler registrarServicio(String idCliente, String idEmpleado, List<String> referencias, LocalDate fechaAlquiler) throws AppException {
        return servicioAlquilerService.registrarServicio(idCliente, idEmpleado, referencias, fechaAlquiler);
    }
    public ServicioAlquiler consultarServicio(int numero) throws AppException { return servicioAlquilerService.consultarPorNumero(numero); }
    public List<ServicioAlquiler> consultarServiciosVigentesPorCliente(String idCliente) throws AppException {
        return servicioAlquilerService.consultarVigentesPorCliente(idCliente);
    }
    public List<ServicioAlquiler> consultarServiciosPorFecha(LocalDate fecha) throws AppException {
        return servicioAlquilerService.consultarPorFecha(fecha);
    }
    public Map<String, List<Prenda>> consultarPrendasPorTalla(String talla) throws AppException {
        return prendaService.consultarPorTallaAgrupado(talla);
    }
    public void registrarPrendaLavanderia(String referencia, boolean prioridad) throws AppException {
        lavanderiaService.registrarPrenda(referencia, prioridad);
    }
    public List<LavanderiaItem> visualizarLavanderia() throws AppException {
        return lavanderiaService.listarPendientes();
    }
    public String enviarLavanderia(int cantidad) throws AppException {
        return lavanderiaService.enviarTanda(cantidad);
    }
}
