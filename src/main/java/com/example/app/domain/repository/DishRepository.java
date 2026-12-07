package com.example.app.domain.repository;

import com.example.app.domain.entity.Dish;
import java.util.List;

public interface DishRepository {
    List<Dish> findAll();
    void add(String name, int price);
    void update(Dish dish);
    void delete(int id);
}
