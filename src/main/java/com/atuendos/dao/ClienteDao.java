package com.atuendos.dao;

import com.atuendos.config.ConnectionManager;
import com.atuendos.exception.AppException;
import com.atuendos.exception.DataAccessException;
import com.atuendos.model.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ClienteDao {
    public void save(Cliente cliente) throws AppException {
        String sql = "INSERT INTO clientes (identificacion, nombre, direccion, telefono, correo) VALUES (?, ?, ?, ?, ?)";
        try (Connection cn = ConnectionManager.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, cliente.getIdentificacion());
            ps.setString(2, cliente.getNombre());
            ps.setString(3, cliente.getDireccion());
            ps.setString(4, cliente.getTelefono());
            ps.setString(5, cliente.getCorreo());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DataAccessException("Error al guardar cliente.", e);
        }
    }

    public Cliente findById(String identificacion) throws AppException {
        String sql = "SELECT * FROM clientes WHERE identificacion = ?";
        try (Connection cn = ConnectionManager.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, identificacion);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Cliente(rs.getString("identificacion"), rs.getString("nombre"),
                            rs.getString("direccion"), rs.getString("telefono"), rs.getString("correo"));
                }
                return null;
            }
        } catch (SQLException e) {
            throw new DataAccessException("Error al consultar cliente.", e);
        }
    }
}
