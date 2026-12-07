package com.example.app.domain.repository;

import java.util.List;

public interface OrderRepository {
    void save(String customer, String items, int total);
    List<String> findAll();
    void delete(int id);
}
