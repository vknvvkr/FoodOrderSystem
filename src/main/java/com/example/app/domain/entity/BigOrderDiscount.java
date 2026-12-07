package com.example.app.domain.entity;

// Скидка 10%
public class BigOrderDiscount implements DiscountStrategy {
    public int apply(int total) { return total - total / 10; }
}
