package com.example.app.presentation.controller;

import com.example.app.application.dto.DishDto;
import com.example.app.application.usecase.FoodUseCase;
import java.util.List;

public class FoodController {
    private final FoodUseCase food;

    public FoodController(FoodUseCase food) { this.food = food; }

    public String restaurantName() { return food.getRestaurantName(); }
    public List<DishDto> menu() { return food.getMenu(); }
    public void addDish(String name, String price) { food.addDish(name.trim(), number(price)); }
    public void updateDish(int id, String name, String price) { food.updateDish(id, name.trim(), number(price)); }
    public void deleteDish(int id) { food.deleteDish(id); }
    public void addToCart(int id) { food.addToCart(id); }
    public void clearCart() { food.clearCart(); }
    public String cart() { return food.getCartText(); }
    public void placeOrder(String name) { food.placeOrder(name.trim()); }
    public List<String> orders() { return food.getOrders(); }
    public void deleteOrder(String number) { food.deleteOrder(number(number)); }

    private int number(String text) {
        try {
            return Integer.parseInt(text.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Введите целое число");
        }
    }
}
