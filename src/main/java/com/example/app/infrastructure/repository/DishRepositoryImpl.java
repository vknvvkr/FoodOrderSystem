package com.example.app.infrastructure.repository;

import com.example.app.domain.entity.Dish;
import com.example.app.domain.repository.DishRepository;
import com.example.app.infrastructure.datasource.DatabaseConfig;
import java.sql.*;
import java.util.*;

public class DishRepositoryImpl implements DishRepository {
    private final DatabaseConfig db;

    public DishRepositoryImpl(DatabaseConfig db) {
        this.db = db;
        db.execute("CREATE TABLE IF NOT EXISTS dishes(id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT, price INTEGER)");
        if (findAll().isEmpty()) {
            add("Бургер", 2100);
            add("Пицца", 2700);
            add("Картофель фри", 800);
            add("Апельсиновый сок", 500);
        }
    }

    public List<Dish> findAll() {
        List<Dish> list = new ArrayList<>();
        try (Connection c = db.connect(); Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM dishes")) {
            while (rs.next()) list.add(new Dish(rs.getInt("id"), rs.getString("name"), rs.getInt("price")));
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка БД: " + e.getMessage(), e);
        }
        return list;
    }

    public void add(String name, int price) {
        db.execute("INSERT INTO dishes(name, price) VALUES(?, ?)", name, price);
    }
    public void update(Dish d) {
        db.execute("UPDATE dishes SET name = ?, price = ? WHERE id = ?", d.getName(), d.getPrice(), d.getId());
    }
    public void delete(int id) {
        db.execute("DELETE FROM dishes WHERE id = ?", id);
    }
}
