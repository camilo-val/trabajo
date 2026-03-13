package com.atuendos.app;

import com.atuendos.adapter.ExternalLaundryProvider;
import com.atuendos.adapter.LavanderiaAdapter;
import com.atuendos.config.ConnectionManager;
import com.atuendos.dao.ClienteDao;
import com.atuendos.dao.EmpleadoDao;
import com.atuendos.dao.LavanderiaDao;
import com.atuendos.dao.PrendaDao;
import com.atuendos.dao.ServicioAlquilerDao;
import com.atuendos.exception.AppException;
import com.atuendos.facade.SistemaAlquilerFacade;
import com.atuendos.factory.PrendaFactory;
import com.atuendos.model.Cliente;
import com.atuendos.model.Empleado;
import com.atuendos.model.LavanderiaItem;
import com.atuendos.model.Prenda;
import com.atuendos.model.ServicioAlquiler;
import com.atuendos.model.enums.AccesorioCaballero;
import com.atuendos.model.enums.TipoTraje;
import com.atuendos.service.ClienteService;
import com.atuendos.service.EmpleadoService;
import com.atuendos.service.LavanderiaService;
import com.atuendos.service.PrendaService;
import com.atuendos.service.ServicioAlquilerService;
import com.atuendos.util.InputUtils;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try {
            ConnectionManager.init();
            SistemaAlquilerFacade facade = buildFacade();
            runMenu(facade);
        } catch (IOException e) {
            System.out.println("Error cargando la configuración: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("No fue posible iniciar la aplicación: " + e.getMessage());
        }
    }

    private static SistemaAlquilerFacade buildFacade() {
        ClienteDao clienteDao = new ClienteDao();
        EmpleadoDao empleadoDao = new EmpleadoDao();
        PrendaDao prendaDao = new PrendaDao();
        ServicioAlquilerDao servicioDao = new ServicioAlquilerDao(clienteDao, empleadoDao, prendaDao);
        LavanderiaDao lavanderiaDao = new LavanderiaDao(prendaDao);

        ClienteService clienteService = new ClienteService(clienteDao);
        EmpleadoService empleadoService = new EmpleadoService(empleadoDao);
        PrendaService prendaService = new PrendaService(prendaDao);
        ServicioAlquilerService servicioService = new ServicioAlquilerService(clienteService, empleadoService, prendaService, servicioDao);
        LavanderiaService lavanderiaService = new LavanderiaService(prendaService, lavanderiaDao, new LavanderiaAdapter(new ExternalLaundryProvider()));

        return new SistemaAlquilerFacade(clienteService, empleadoService, prendaService, servicioService, lavanderiaService);
    }

    private static void runMenu(SistemaAlquilerFacade facade) {
        Scanner scanner = new Scanner(System.in);
        boolean continuar = true;

        while (continuar) {
            mostrarMenu();
            int opcion = InputUtils.readInt(scanner, "Seleccione una opción: ");
            try {
                switch (opcion) {
                    case 1 -> registrarCliente(scanner, facade);
                    case 2 -> registrarEmpleado(scanner, facade);
                    case 3 -> registrarPrenda(scanner, facade);
                    case 4 -> registrarServicio(scanner, facade);
                    case 5 -> consultarServicio(scanner, facade);
                    case 6 -> consultarServiciosPorCliente(scanner, facade);
                    case 7 -> consultarServiciosPorFecha(scanner, facade);
                    case 8 -> consultarPrendasPorTalla(scanner, facade);
                    case 9 -> registrarLavanderia(scanner, facade);
                    case 10 -> visualizarLavanderia(facade);
                    case 11 -> enviarLavanderia(scanner, facade);
                    case 0 -> continuar = false;
                    default -> System.out.println("Opción inválida.");
                }
            } catch (AppException e) {
                System.out.println("Operación no realizada: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Ocurrió un error inesperado, pero la aplicación continúa activa: " + e.getMessage());
            }
            System.out.println();
        }

        System.out.println("Aplicación finalizada.");
    }

    private static void mostrarMenu() {
        System.out.println("==============================================");
        System.out.println("     SISTEMA DE ALQUILER - LOS ATUENDOS");
        System.out.println("==============================================");
        System.out.println("1. Registrar cliente");
        System.out.println("2. Registrar empleado");
        System.out.println("3. Registrar prenda");
        System.out.println("4. Registrar servicio de alquiler");
        System.out.println("5. Consultar servicio por número");
        System.out.println("6. Consultar servicios vigentes por cliente");
        System.out.println("7. Consultar servicios por fecha de alquiler");
        System.out.println("8. Consultar prendas por talla");
        System.out.println("9. Registrar prenda para lavandería");
        System.out.println("10. Visualizar listado de lavandería");
        System.out.println("11. Enviar prendas a lavandería");
        System.out.println("0. Salir");
    }

    private static void registrarCliente(Scanner scanner, SistemaAlquilerFacade facade) throws AppException {
        String identificacion = InputUtils.readRequired(scanner, "Identificación: ");
        String nombre = InputUtils.readRequired(scanner, "Nombre: ");
        String direccion = InputUtils.readRequired(scanner, "Dirección: ");
        String telefono = InputUtils.readRequired(scanner, "Teléfono: ");
        String correo = InputUtils.readRequired(scanner, "Correo: ");

        facade.registrarCliente(new Cliente(identificacion, nombre, direccion, telefono, correo));
        System.out.println("Cliente registrado correctamente.");
    }

    private static void registrarEmpleado(Scanner scanner, SistemaAlquilerFacade facade) throws AppException {
        String identificacion = InputUtils.readRequired(scanner, "Identificación: ");
        String nombre = InputUtils.readRequired(scanner, "Nombre: ");
        String direccion = InputUtils.readRequired(scanner, "Dirección: ");
        String telefono = InputUtils.readRequired(scanner, "Teléfono: ");
        String cargo = InputUtils.readRequired(scanner, "Cargo: ");

        facade.registrarEmpleado(new Empleado(identificacion, nombre, direccion, telefono, cargo));
        System.out.println("Empleado registrado correctamente.");
    }

    private static void registrarPrenda(Scanner scanner, SistemaAlquilerFacade facade) throws AppException {
        System.out.println("Tipos de prenda:");
        System.out.println("1. Vestido dama");
        System.out.println("2. Traje caballero");
        System.out.println("3. Disfraz");

        int tipo = InputUtils.readInt(scanner, "Seleccione el tipo: ");
        String referencia = InputUtils.readRequired(scanner, "Referencia: ");
        String color = InputUtils.readRequired(scanner, "Color: ");
        String marca = InputUtils.readRequired(scanner, "Marca: ");
        String talla = InputUtils.readRequired(scanner, "Talla: ");
        double valorAlquiler = InputUtils.readDouble(scanner, "Valor del alquiler: ");

        Prenda prenda;
        switch (tipo) {
            case 1 -> {
                boolean pedreria = InputUtils.readBoolean(scanner, "¿Tiene pedrería?");
                boolean largo = InputUtils.readBoolean(scanner, "¿Es largo?");
                int piezas = InputUtils.readInt(scanner, "Cantidad de piezas: ");
                prenda = PrendaFactory.crearVestidoDama(referencia, color, marca, talla, valorAlquiler, pedreria, largo, piezas);
            }
            case 2 -> {
                System.out.println("Tipo traje: 1.CONVENCIONAL  2.FRAC  3.SACOLEVA  4.OTRO");
                int tipoTrajeOpt = InputUtils.readInt(scanner, "Seleccione: ");
                TipoTraje tipoTraje = switch (tipoTrajeOpt) {
                    case 1 -> TipoTraje.CONVENCIONAL;
                    case 2 -> TipoTraje.FRAC;
                    case 3 -> TipoTraje.SACOLEVA;
                    default -> TipoTraje.OTRO;
                };
                System.out.println("Accesorio: 1.CORBATA  2.CORBATIN  3.PLASTRON  4.NINGUNO");
                int accesorioOpt = InputUtils.readInt(scanner, "Seleccione: ");
                AccesorioCaballero accesorio = switch (accesorioOpt) {
                    case 1 -> AccesorioCaballero.CORBATA;
                    case 2 -> AccesorioCaballero.CORBATIN;
                    case 3 -> AccesorioCaballero.PLASTRON;
                    default -> AccesorioCaballero.NINGUNO;
                };
                prenda = PrendaFactory.crearTrajeCaballero(referencia, color, marca, talla, valorAlquiler, tipoTraje, accesorio);
            }
            case 3 -> {
                String nombreDisfraz = InputUtils.readRequired(scanner, "Nombre del disfraz: ");
                prenda = PrendaFactory.crearDisfraz(referencia, color, marca, talla, valorAlquiler, nombreDisfraz);
            }
            default -> throw new AppException("Tipo de prenda inválido.");
        }

        facade.registrarPrenda(prenda);
        System.out.println("Prenda registrada correctamente.");
    }

    private static void registrarServicio(Scanner scanner, SistemaAlquilerFacade facade) throws AppException {
        String idCliente = InputUtils.readRequired(scanner, "Identificación del cliente: ");
        String idEmpleado = InputUtils.readRequired(scanner, "Identificación del empleado: ");
        LocalDate fechaAlquiler = InputUtils.readDate(scanner, "Fecha de alquiler");

        List<String> referencias = new ArrayList<>();
        while (true) {
            String referencia = InputUtils.readRequired(scanner, "Referencia de prenda: ");
            referencias.add(referencia);
            boolean otra = InputUtils.readBoolean(scanner, "¿Desea agregar otra prenda?");
            if (!otra) {
                break;
            }
        }

        ServicioAlquiler servicio = facade.registrarServicio(idCliente, idEmpleado, referencias, fechaAlquiler);
        System.out.println("Servicio registrado correctamente. Número generado: " + servicio.getNumero());
        System.out.println(servicio);
    }

    private static void consultarServicio(Scanner scanner, SistemaAlquilerFacade facade) throws AppException {
        int numero = InputUtils.readInt(scanner, "Número del servicio: ");
        System.out.println(facade.consultarServicio(numero));
    }

    private static void consultarServiciosPorCliente(Scanner scanner, SistemaAlquilerFacade facade) throws AppException {
        String identificacion = InputUtils.readRequired(scanner, "Identificación del cliente: ");
        List<ServicioAlquiler> servicios = facade.consultarServiciosVigentesPorCliente(identificacion);
        if (servicios.isEmpty()) {
            System.out.println("El cliente no tiene servicios vigentes.");
            return;
        }
        for (ServicioAlquiler servicio : servicios) {
            System.out.println(servicio);
        }
    }

    private static void consultarServiciosPorFecha(Scanner scanner, SistemaAlquilerFacade facade) throws AppException {
        LocalDate fecha = InputUtils.readDate(scanner, "Fecha de alquiler");
        List<ServicioAlquiler> servicios = facade.consultarServiciosPorFecha(fecha);
        if (servicios.isEmpty()) {
            System.out.println("No hay servicios para esa fecha.");
            return;
        }
        for (ServicioAlquiler servicio : servicios) {
            System.out.println(servicio);
        }
    }

    private static void consultarPrendasPorTalla(Scanner scanner, SistemaAlquilerFacade facade) throws AppException {
        String talla = InputUtils.readRequired(scanner, "Talla a consultar: ");
        Map<String, List<Prenda>> agrupadas = facade.consultarPrendasPorTalla(talla);
        if (agrupadas.isEmpty()) {
            System.out.println("No hay prendas con esa talla.");
            return;
        }
        for (Map.Entry<String, List<Prenda>> entry : agrupadas.entrySet()) {
            System.out.println("Tipo: " + entry.getKey());
            for (Prenda prenda : entry.getValue()) {
                System.out.println("  - " + prenda);
            }
        }
    }

    private static void registrarLavanderia(Scanner scanner, SistemaAlquilerFacade facade) throws AppException {
        String referencia = InputUtils.readRequired(scanner, "Referencia de la prenda: ");
        boolean prioridad = InputUtils.readBoolean(scanner, "¿Enviar con prioridad?");
        facade.registrarPrendaLavanderia(referencia, prioridad);
        System.out.println("Prenda registrada en la cola de lavandería.");
    }

    private static void visualizarLavanderia(SistemaAlquilerFacade facade) throws AppException {
        List<LavanderiaItem> items = facade.visualizarLavanderia();
        if (items.isEmpty()) {
            System.out.println("No hay prendas pendientes en lavandería.");
            return;
        }
        for (LavanderiaItem item : items) {
            System.out.println(item);
        }
    }

    private static void enviarLavanderia(Scanner scanner, SistemaAlquilerFacade facade) throws AppException {
        int cantidad = InputUtils.readInt(scanner, "Cantidad de prendas a enviar: ");
        System.out.println(facade.enviarLavanderia(cantidad));
    }
}
