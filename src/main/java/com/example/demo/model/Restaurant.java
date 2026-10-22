
package com.example.demo.model;

import java.util.ArrayList;
import java.util.List;

public class Restaurant {

    private long id;
    private String name;
    private List<FoodItem> menu = new ArrayList<>();

    public Restaurant() {
    }

    public Restaurant(long id, String name, List<FoodItem> menu) {
        this.id = id;
        this.name = name;
        this.menu = menu;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<FoodItem> getMenu() {
        return menu;
    }

    public void setMenu(List<FoodItem> menu) {
        this.menu = menu;
    }

    public void addFoodItem(FoodItem foodItem) {
        if (foodItem != null) {
            menu.add(foodItem);
        }
    }

    @Override
    public String toString() {
        return "Restaurant{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", menu=" + menu +
                '}';
    }
}
