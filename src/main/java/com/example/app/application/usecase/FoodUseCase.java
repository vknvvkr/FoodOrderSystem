package com.example.app.application.usecase;

import com.example.app.application.dto.DishDto;
import java.util.List;

public interface FoodUseCase {
    String getRestaurantName();
    List<DishDto> getMenu();
    void addDish(String name, int price);
    void updateDish(int id, String name, int price);
    void deleteDish(int id);
    void addToCart(int dishId);
    void clearCart();
    String getCartText();
    void placeOrder(String customerName);
    List<String> getOrders();
    void deleteOrder(int id);
}
