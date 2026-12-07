package com.example.app.domain.entity;

// Паттерн Strategy: разные способы расчёта итоговой суммы
public interface DiscountStrategy {
    int apply(int total);
}
