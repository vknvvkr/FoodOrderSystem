package com.example.app.domain.entity;

import java.util.*;

public class Order {
    private final List<Dish> dishes = new ArrayList<>();

    public void addDish(Dish dish) { dishes.add(dish); }
    public void clear() { dishes.clear(); }
    public boolean isEmpty() { return dishes.isEmpty(); }

    // удаляем из корзины блюда по id (Iterator)
    public void removeDish(int id) {
        Iterator<Dish> iterator = dishes.iterator();
        while (iterator.hasNext()) {
            if (iterator.next().getId() == id) iterator.remove();
        }
    }

    public int getTotal() {
        int total = 0;
        for (Dish dish : dishes) total += dish.getPrice();
        return total;
    }

    public DiscountStrategy getDiscount() {
        if (getTotal() >= 5000) return new BigOrderDiscount();
        return new NoDiscount();
    }

    public int getFinalTotal() { return getDiscount().apply(getTotal()); }

    // Map: название блюда -> количество
    public String getSummary() {
        Map<String, Integer> count = new LinkedHashMap<>();
        for (Dish dish : dishes) {
            count.put(dish.getName(), count.getOrDefault(dish.getName(), 0) + 1);
        }
        List<String> parts = new ArrayList<>();
        for (String name : count.keySet()) parts.add(name + " x" + count.get(name));
        return String.join(", ", parts);
    }
}
