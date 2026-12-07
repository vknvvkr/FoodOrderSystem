package com.example.app.domain.entity;

public class NoDiscount implements DiscountStrategy {
    public int apply(int total) { return total; }
}
