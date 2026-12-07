package com.example.app.application.usecase;

import com.example.app.application.dto.DishDto;
import com.example.app.domain.entity.*;
import com.example.app.domain.repository.*;
import java.util.*;

public class FoodService implements FoodUseCase {
    private final Restaurant restaurant = new Restaurant("McDonald's");
    private final Order order = new Order();
    private final DishRepository dishes;
    private final OrderRepository orders;

    public FoodService(DishRepository dishes, OrderRepository orders) {
        this.dishes = dishes;
        this.orders = orders;
    }

    private Menu menu() { return new Menu(dishes.findAll()); }

    public String getRestaurantName() { return restaurant.getName(); }

    public List<DishDto> getMenu() {
        List<DishDto> result = new ArrayList<>();
        for (Dish d : menu().getDishes()) {
            result.add(new DishDto(d.getId(), d.getName(), d.getPrice()));
        }
        return result;
    }

    private void check(int id, String name, int price) {
        if (name.isBlank() || price <= 0) throw new IllegalArgumentException("Введите название и цену больше 0");
        if (menu().nameExists(name, id)) throw new IllegalArgumentException("Такое блюдо уже есть");
    }

    public void addDish(String name, int price) {
        check(0, name, price);
        dishes.add(name, price);
    }

    public void updateDish(int id, String name, int price) {
        check(id, name, price);
        dishes.update(new Dish(id, name, price));
    }

    public void deleteDish(int id) {
        dishes.delete(id);
        order.removeDish(id);
    }

    public void addToCart(int dishId) {
        Dish dish = menu().findById(dishId);
        if (dish == null) throw new IllegalArgumentException("Такого блюда нет!");
        order.addDish(dish);
    }

    public void clearCart() { order.clear(); }

    public String getCartText() {
        if (order.isEmpty()) return "Корзина пуста";
        return order.getSummary() + " | Итого: " + order.getFinalTotal() + " тенге"
                + (order.getTotal() >= 5000 ? " (скидка 10%)" : "");
    }

    public void placeOrder(String customerName) {
        if (customerName.isBlank()) throw new IllegalArgumentException("Введите имя клиента");
        if (order.isEmpty()) throw new IllegalArgumentException("Корзина пуста");
        Customer customer = new Customer(customerName);
        orders.save(customer.getName(), order.getSummary(), order.getFinalTotal());
        order.clear();
    }

    public List<String> getOrders() { return orders.findAll(); }
    public void deleteOrder(int id) { orders.delete(id); }
}
