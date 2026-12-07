package com.example.app.infrastructure.datasource;

import java.io.InputStream;
import java.sql.*;
import java.util.Properties;

public class DatabaseConfig {
    private final String url;

    public DatabaseConfig() {
        try (InputStream in = getClass().getResourceAsStream("/db.properties")) {
            Properties p = new Properties();
            p.load(in);
            url = p.getProperty("db.url");
        } catch (Exception e) {
            throw new RuntimeException("Не найден db.properties", e);
        }
    }

    public Connection connect() throws SQLException {
        return DriverManager.getConnection(url);
    }

    // выполняет INSERT, UPDATE, DELETE, CREATE
    public void execute(String sql, Object... values) {
        try (Connection c = connect(); PreparedStatement st = c.prepareStatement(sql)) {
            for (int i = 0; i < values.length; i++) st.setObject(i + 1, values[i]);
            st.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка БД: " + e.getMessage(), e);
        }
    }
}
