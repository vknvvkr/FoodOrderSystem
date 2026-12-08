package org.example.infrastructure.datasource;

import java.sql.*;
import java.util.Properties;

public class DatabaseConfig {

    private String url;

    public DatabaseConfig() throws Exception {

        Properties p = new Properties();

        try (var in = getClass()
                .getResourceAsStream("/db.properties")) {
            p.load(in);
        }

        url = p.getProperty("url");

        try (var c = connect();
             var s = c.createStatement()) {

            s.executeUpdate("""
                CREATE TABLE IF NOT EXISTS customers (
                    login TEXT PRIMARY KEY,
                    name TEXT,
                    password TEXT
                )
                """);

            s.executeUpdate("""
                CREATE TABLE IF NOT EXISTS bookings (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    login TEXT,
                    movie TEXT,
                    seat INTEGER,
                    paid INTEGER,
                    cancelled INTEGER
                )
                """);
        }
    }

    public Connection connect() throws SQLException {
        return DriverManager.getConnection(url);
    }
}