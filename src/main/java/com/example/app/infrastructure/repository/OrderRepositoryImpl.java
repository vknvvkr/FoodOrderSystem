package com.example.app.infrastructure.repository;

import com.example.app.domain.repository.OrderRepository;
import com.example.app.infrastructure.datasource.DatabaseConfig;
import java.sql.*;
import java.util.*;

public class OrderRepositoryImpl implements OrderRepository {
    private final DatabaseConfig db;

    public OrderRepositoryImpl(DatabaseConfig db) {
        this.db = db;
        db.execute("CREATE TABLE IF NOT EXISTS orders(id INTEGER PRIMARY KEY AUTOINCREMENT, customer TEXT, items TEXT, total INTEGER)");
    }

    public void save(String customer, String items, int total) {
        db.execute("INSERT INTO orders(customer, items, total) VALUES(?, ?, ?)", customer, items, total);
    }

    public List<String> findAll() {
        List<String> list = new ArrayList<>();
        try (Connection c = db.connect(); Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM orders")) {
            while (rs.next()) {
                list.add("№" + rs.getInt("id") + " " + rs.getString("customer") + ": "
                        + rs.getString("items") + " = " + rs.getInt("total") + " тенге");
            }
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка БД: " + e.getMessage(), e);
        }
        return list;
    }

    public void delete(int id) {
        db.execute("DELETE FROM orders WHERE id = ?", id);
    }
}
