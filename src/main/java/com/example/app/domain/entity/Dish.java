package com.example.app.domain.entity;

public class Dish {
    private final int id;
    private final String name;
    private final int price;

    public Dish(int id, String name, int price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }
    public int getId() { return id; }
    public String getName() { return name; }
    public int getPrice() { return price; }
}
