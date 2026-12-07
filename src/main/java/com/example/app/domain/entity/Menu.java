package com.example.app.domain.entity;

import java.util.*;

public class Menu {
    private final List<Dish> dishes;

    public Menu(List<Dish> dishes) { this.dishes = dishes; }

    public List<Dish> getDishes() { return dishes; }

    public Dish findById(int id) {
        for (Dish dish : dishes) {
            if (dish.getId() == id) return dish;
        }
        return null;
    }

    // Set хранит только уникальные названия
    public boolean nameExists(String name, int ignoreId) {
        Set<String> names = new HashSet<>();
        for (Dish dish : dishes) {
            if (dish.getId() != ignoreId) names.add(dish.getName().toLowerCase());
        }
        return names.contains(name.toLowerCase());
    }
}
