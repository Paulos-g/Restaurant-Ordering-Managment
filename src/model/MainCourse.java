package model;

//In real world terms MainCourse represents
//  the actual food you eat in a restaurant
//  — the main dishes on the menu.

public class MainCourse extends FoodItem {

    public MainCourse(int id, String name, double price) {
        super(id, name, price); // calls FoodItem's constructor
    }

    @Override
    public String getCategory() {
        return "Main Course";
    }
}
