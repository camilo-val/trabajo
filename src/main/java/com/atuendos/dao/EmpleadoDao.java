package com.atuendos.dao;

import com.atuendos.config.ConnectionManager;
import com.atuendos.exception.AppException;
import com.atuendos.exception.DataAccessException;
import com.atuendos.model.Empleado;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class EmpleadoDao {
    public void save(Empleado empleado) throws AppException {
        String sql = "INSERT INTO empleados (identificacion, nombre, direccion, telefono, cargo) VALUES (?, ?, ?, ?, ?)";
        try (Connection cn = ConnectionManager.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, empleado.getIdentificacion());
            ps.setString(2, empleado.getNombre());
            ps.setString(3, empleado.getDireccion());
            ps.setString(4, empleado.getTelefono());
            ps.setString(5, empleado.getCargo());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DataAccessException("Error al guardar empleado.", e);
        }
    }

    public Empleado findById(String identificacion) throws AppException {
        String sql = "SELECT * FROM empleados WHERE identificacion = ?";
        try (Connection cn = ConnectionManager.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, identificacion);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Empleado(rs.getString("identificacion"), rs.getString("nombre"),
                            rs.getString("direccion"), rs.getString("telefono"), rs.getString("cargo"));
                }
                return null;
            }
        } catch (SQLException e) {
            throw new DataAccessException("Error al consultar empleado.", e);
        }
    }
}
