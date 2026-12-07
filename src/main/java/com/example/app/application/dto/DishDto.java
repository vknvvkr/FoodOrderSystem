package com.example.app.application.dto;

public record DishDto(int id, String name, int price) {
    @Override
    public String toString() { return name + " — " + price + " тенге"; }
}
