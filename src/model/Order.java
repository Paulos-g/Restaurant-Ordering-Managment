package model;

import java.util.ArrayList;

public class Order {
    private int orderId;
    private ArrayList<FoodItem> items;

    public Order(int orderId, ArrayList<FoodItem> items) {
        // orderId = 101
        // items = cart
        this.orderId = orderId;
        this.items = items;
    }

    // getter
    public int getOrder() {
        return orderId;
    }

    //
    public ArrayList<FoodItem> getItems() {
        return items;
    }

    // total price calculator
    public double calculateTotal() {
        double total = 0;
        for (FoodItem food : items) {
            total += food.getPrice();
        }
        return total;
    }

}