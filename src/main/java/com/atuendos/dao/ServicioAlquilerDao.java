package com.atuendos.dao;

import com.atuendos.builder.ServicioAlquilerBuilder;
import com.atuendos.composite.GrupoPrendas;
import com.atuendos.composite.PrendaItem;
import com.atuendos.config.ConnectionManager;
import com.atuendos.exception.AppException;
import com.atuendos.exception.DataAccessException;
import com.atuendos.model.Cliente;
import com.atuendos.model.Empleado;
import com.atuendos.model.Prenda;
import com.atuendos.model.ServicioAlquiler;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ServicioAlquilerDao {
    private final ClienteDao clienteDao;
    private final EmpleadoDao empleadoDao;
    private final PrendaDao prendaDao;

    public ServicioAlquilerDao(ClienteDao clienteDao, EmpleadoDao empleadoDao, PrendaDao prendaDao) {
        this.clienteDao = clienteDao;
        this.empleadoDao = empleadoDao;
        this.prendaDao = prendaDao;
    }

    public int nextNumero() throws AppException {
        String sql = "SELECT COALESCE(MAX(numero), 0) + 1 siguiente FROM servicios_alquiler";
        try (Connection cn = ConnectionManager.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return rs.getInt("siguiente");
            }
            return 1;
        } catch (SQLException e) {
            throw new DataAccessException("Error al generar consecutivo de servicio.", e);
        }
    }

    public void save(ServicioAlquiler servicio) throws AppException {
        String sqlServicio = "INSERT INTO servicios_alquiler (numero, fecha_solicitud, fecha_alquiler, id_empleado, id_cliente) VALUES (?, ?, ?, ?, ?)";
        String sqlDetalle = "INSERT INTO detalle_servicio (numero_servicio, referencia_prenda) VALUES (?, ?)";
        try (Connection cn = ConnectionManager.getConnection()) {
            cn.setAutoCommit(false);
            try (PreparedStatement ps1 = cn.prepareStatement(sqlServicio);
                 PreparedStatement ps2 = cn.prepareStatement(sqlDetalle)) {
                ps1.setInt(1, servicio.getNumero());
                ps1.setDate(2, Date.valueOf(servicio.getFechaSolicitud()));
                ps1.setDate(3, Date.valueOf(servicio.getFechaAlquiler()));
                ps1.setString(4, servicio.getEmpleado().getIdentificacion());
                ps1.setString(5, servicio.getCliente().getIdentificacion());
                ps1.executeUpdate();

                for (Prenda prenda : servicio.getDetalle().obtenerPrendas()) {
                    ps2.setInt(1, servicio.getNumero());
                    ps2.setString(2, prenda.getReferencia());
                    ps2.addBatch();
                }
                ps2.executeBatch();
                cn.commit();
            } catch (SQLException e) {
                cn.rollback();
                throw e;
            } finally {
                cn.setAutoCommit(true);
            }
        } catch (SQLException e) {
            throw new DataAccessException("Error al guardar servicio de alquiler.", e);
        }
    }

    public ServicioAlquiler findByNumero(int numero) throws AppException {
        String sql = "SELECT * FROM servicios_alquiler WHERE numero = ?";
        try (Connection cn = ConnectionManager.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, numero);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return buildServicio(rs);
                }
                return null;
            }
        } catch (SQLException e) {
            throw new DataAccessException("Error al consultar servicio.", e);
        }
    }

    public List<ServicioAlquiler> findVigentesByCliente(String identificacionCliente) throws AppException {
        String sql = "SELECT * FROM servicios_alquiler WHERE id_cliente = ? AND fecha_alquiler >= CURDATE() ORDER BY fecha_alquiler";
        List<ServicioAlquiler> list = new ArrayList<>();
        try (Connection cn = ConnectionManager.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, identificacionCliente);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(buildServicio(rs));
                }
                return list;
            }
        } catch (SQLException e) {
            throw new DataAccessException("Error al consultar servicios vigentes del cliente.", e);
        }
    }

    public List<ServicioAlquiler> findByFechaAlquiler(LocalDate fechaAlquiler) throws AppException {
        String sql = "SELECT * FROM servicios_alquiler WHERE fecha_alquiler = ? ORDER BY numero";
        List<ServicioAlquiler> list = new ArrayList<>();
        try (Connection cn = ConnectionManager.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setDate(1, Date.valueOf(fechaAlquiler));
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(buildServicio(rs));
                }
                return list;
            }
        } catch (SQLException e) {
            throw new DataAccessException("Error al consultar servicios por fecha.", e);
        }
    }

    private ServicioAlquiler buildServicio(ResultSet rs) throws SQLException, AppException {
        int numero = rs.getInt("numero");
        LocalDate fechaSolicitud = rs.getDate("fecha_solicitud").toLocalDate();
        LocalDate fechaAlquiler = rs.getDate("fecha_alquiler").toLocalDate();
        Empleado empleado = empleadoDao.findById(rs.getString("id_empleado"));
        Cliente cliente = clienteDao.findById(rs.getString("id_cliente"));

        GrupoPrendas grupo = new GrupoPrendas();
        for (Prenda prenda : findPrendasByServicio(numero)) {
            grupo.agregar(new PrendaItem(prenda));
        }

        return new ServicioAlquilerBuilder()
                .numero(numero)
                .fechaSolicitud(fechaSolicitud)
                .fechaAlquiler(fechaAlquiler)
                .empleado(empleado)
                .cliente(cliente)
                .detalle(grupo)
                .build();
    }

    private List<Prenda> findPrendasByServicio(int numeroServicio) throws AppException {
        String sql = "SELECT referencia_prenda FROM detalle_servicio WHERE numero_servicio = ?";
        List<Prenda> prendas = new ArrayList<>();
        try (Connection cn = ConnectionManager.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, numeroServicio);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    prendas.add(prendaDao.findByReferencia(rs.getString("referencia_prenda")));
                }
                return prendas;
            }
        } catch (SQLException e) {
            throw new DataAccessException("Error al consultar detalle del servicio.", e);
        }
    }
}
