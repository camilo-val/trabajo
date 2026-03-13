package com.atuendos.config;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public final class ConnectionManager {
    private static String url;
    private static String user;
    private static String password;

    private ConnectionManager() {
    }

    public static void init() throws IOException {
        Properties properties = new Properties();
        try (InputStream input = ConnectionManager.class.getClassLoader().getResourceAsStream("application.properties")) {
            if (input == null) {
                throw new IOException("No se encontró application.properties");
            }
            properties.load(input);
        }
        url = properties.getProperty("db.url");
        user = properties.getProperty("db.user");
        password = properties.getProperty("db.password");
    }

    public static Connection getConnection() throws SQLException {
        if (url == null) {
            throw new SQLException("Debe inicializar ConnectionManager antes de usarlo.");
        }
        return DriverManager.getConnection(url, user, password);
    }
}
