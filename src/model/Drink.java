package model;

public class Drink extends FoodItem {
    // so the Drink is extended from the FoodItem parent
    public Drink(int id, String name, double price) {
        super(id, name, price); // the values are passed to the constructor of FoodItem.
    }

    @Override // This method already exists in the parent class, and I am replacing its
              // behavior.

    public String getCategory() {
        return "Drink";
    }
}
