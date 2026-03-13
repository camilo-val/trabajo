package com.atuendos.dao;

import com.atuendos.config.ConnectionManager;
import com.atuendos.exception.AppException;
import com.atuendos.exception.DataAccessException;
import com.atuendos.model.LavanderiaItem;
import com.atuendos.model.Prenda;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class LavanderiaDao {
    private final PrendaDao prendaDao;

    public LavanderiaDao(PrendaDao prendaDao) {
        this.prendaDao = prendaDao;
    }

    public void registrar(String referencia, boolean prioridad) throws AppException {
        String sql = "INSERT INTO lavanderia_queue (referencia_prenda, prioridad, enviada) VALUES (?, ?, FALSE)";
        try (Connection cn = ConnectionManager.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, referencia);
            ps.setBoolean(2, prioridad);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DataAccessException("Error al registrar prenda para lavandería.", e);
        }
    }

    public List<LavanderiaItem> listarPendientes() throws AppException {
        String sql = "SELECT * FROM lavanderia_queue WHERE enviada = FALSE ORDER BY prioridad DESC, fecha_registro ASC";
        List<LavanderiaItem> items = new ArrayList<>();
        try (Connection cn = ConnectionManager.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                items.add(map(rs));
            }
            return items;
        } catch (SQLException e) {
            throw new DataAccessException("Error al listar lavandería.", e);
        }
    }

    public List<LavanderiaItem> enviarTanda(int cantidad) throws AppException {
        List<LavanderiaItem> pendientes = listarPendientes();
        List<LavanderiaItem> seleccionadas = pendientes.stream().limit(cantidad).toList();
        if (seleccionadas.isEmpty()) {
            return seleccionadas;
        }

        String sql = "UPDATE lavanderia_queue SET enviada = TRUE WHERE id = ?";
        try (Connection cn = ConnectionManager.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            for (LavanderiaItem item : seleccionadas) {
                ps.setLong(1, item.getId());
                ps.addBatch();
            }
            ps.executeBatch();
            return seleccionadas;
        } catch (SQLException e) {
            throw new DataAccessException("Error al enviar tanda a lavandería.", e);
        }
    }

    private LavanderiaItem map(ResultSet rs) throws SQLException, AppException {
        long id = rs.getLong("id");
        Prenda prenda = prendaDao.findByReferencia(rs.getString("referencia_prenda"));
        boolean prioridad = rs.getBoolean("prioridad");
        boolean enviada = rs.getBoolean("enviada");
        return new LavanderiaItem(id, prenda, prioridad, enviada, rs.getTimestamp("fecha_registro").toLocalDateTime());
    }
}
