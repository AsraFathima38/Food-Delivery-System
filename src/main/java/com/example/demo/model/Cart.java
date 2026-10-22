
package com.example.demo.model;

import java.util.HashMap;
import java.util.Map;

public class Cart {

    private Map<FoodItem, Integer> items = new HashMap<>();

    public Cart() {
    }

    public Map<FoodItem, Integer> getItems() {
        return items;
    }

    public void setItems(Map<FoodItem, Integer> items) {
        this.items = items;
    }

    public void addItem(FoodItem foodItem, int quantity) {
        if (foodItem != null && quantity > 0) {
            items.put(
                foodItem,
                items.getOrDefault(foodItem, 0) + quantity
            );
        }
    }

    @Override
    public String toString() {
        return "Cart{" + "items=" + items + '}';
    }
}
