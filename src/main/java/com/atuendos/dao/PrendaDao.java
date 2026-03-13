package com.atuendos.dao;

import com.atuendos.config.ConnectionManager;
import com.atuendos.exception.AppException;
import com.atuendos.exception.DataAccessException;
import com.atuendos.factory.PrendaFactory;
import com.atuendos.model.Disfraz;
import com.atuendos.model.Prenda;
import com.atuendos.model.TrajeCaballero;
import com.atuendos.model.VestidoDama;
import com.atuendos.model.enums.AccesorioCaballero;
import com.atuendos.model.enums.TipoPrenda;
import com.atuendos.model.enums.TipoTraje;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class PrendaDao {
    public void save(Prenda prenda) throws AppException {
        String sql = "INSERT INTO prendas (referencia, tipo, color, marca, talla, valor_alquiler, pedreria, largo, cantidad_piezas, tipo_traje, accesorio, nombre_disfraz) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection cn = ConnectionManager.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, prenda.getReferencia());
            ps.setString(2, prenda.getTipoPrenda().name());
            ps.setString(3, prenda.getColor());
            ps.setString(4, prenda.getMarca());
            ps.setString(5, prenda.getTalla());
            ps.setDouble(6, prenda.getValorAlquiler());

            if (prenda instanceof VestidoDama vestido) {
                ps.setBoolean(7, vestido.isPedreria());
                ps.setBoolean(8, vestido.isLargo());
                ps.setInt(9, vestido.getCantidadPiezas());
                ps.setObject(10, null);
                ps.setObject(11, null);
                ps.setObject(12, null);
            } else if (prenda instanceof TrajeCaballero traje) {
                ps.setObject(7, null);
                ps.setObject(8, null);
                ps.setObject(9, null);
                ps.setString(10, traje.getTipoTraje().name());
                ps.setString(11, traje.getAccesorio().name());
                ps.setObject(12, null);
            } else if (prenda instanceof Disfraz disfraz) {
                ps.setObject(7, null);
                ps.setObject(8, null);
                ps.setObject(9, null);
                ps.setObject(10, null);
                ps.setObject(11, null);
                ps.setString(12, disfraz.getNombreDisfraz());
            } else {
                ps.setObject(7, null);
                ps.setObject(8, null);
                ps.setObject(9, null);
                ps.setObject(10, null);
                ps.setObject(11, null);
                ps.setObject(12, null);
            }
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DataAccessException("Error al guardar prenda.", e);
        }
    }

    public Prenda findByReferencia(String referencia) throws AppException {
        String sql = "SELECT * FROM prendas WHERE referencia = ?";
        try (Connection cn = ConnectionManager.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, referencia);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapPrenda(rs);
                }
                return null;
            }
        } catch (SQLException e) {
            throw new DataAccessException("Error al consultar prenda.", e);
        }
    }

    public boolean isAvailableForDate(String referencia, LocalDate fechaAlquiler) throws AppException {
        String sql = "SELECT COUNT(*) total FROM detalle_servicio ds " +
                "INNER JOIN servicios_alquiler sa ON sa.numero = ds.numero_servicio " +
                "WHERE ds.referencia_prenda = ? AND sa.fecha_alquiler = ?";
        try (Connection cn = ConnectionManager.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, referencia);
            ps.setDate(2, Date.valueOf(fechaAlquiler));
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("total") == 0;
                }
                return true;
            }
        } catch (SQLException e) {
            throw new DataAccessException("Error al validar disponibilidad de prenda.", e);
        }
    }

    public Map<String, List<Prenda>> findByTallaGrouped(String talla) throws AppException {
        String sql = "SELECT * FROM prendas WHERE talla = ? ORDER BY tipo, referencia";
        Map<String, List<Prenda>> result = new LinkedHashMap<>();
        try (Connection cn = ConnectionManager.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, talla);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Prenda p = mapPrenda(rs);
                    result.computeIfAbsent(p.getDescripcionTipo(), k -> new ArrayList<>()).add(p);
                }
                return result;
            }
        } catch (SQLException e) {
            throw new DataAccessException("Error al consultar prendas por talla.", e);
        }
    }

    private Prenda mapPrenda(ResultSet rs) throws SQLException {
        TipoPrenda tipo = TipoPrenda.valueOf(rs.getString("tipo"));
        String referencia = rs.getString("referencia");
        String color = rs.getString("color");
        String marca = rs.getString("marca");
        String talla = rs.getString("talla");
        double valor = rs.getDouble("valor_alquiler");

        return switch (tipo) {
            case VESTIDO_DAMA -> PrendaFactory.crearVestidoDama(referencia, color, marca, talla, valor,
                    rs.getBoolean("pedreria"), rs.getBoolean("largo"), rs.getInt("cantidad_piezas"));
            case TRAJE_CABALLERO -> PrendaFactory.crearTrajeCaballero(referencia, color, marca, talla, valor,
                    TipoTraje.valueOf(rs.getString("tipo_traje")),
                    AccesorioCaballero.valueOf(rs.getString("accesorio")));
            case DISFRAZ -> PrendaFactory.crearDisfraz(referencia, color, marca, talla, valor,
                    rs.getString("nombre_disfraz"));
        };
    }
}
