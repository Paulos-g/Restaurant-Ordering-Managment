package model;

import java.util.ArrayList;

public class Menu {

    private ArrayList<FoodItem> menuItems; // menuItems a list storing a list of FoodItem objects.

    public Menu() {
        menuItems = new ArrayList<>();
    }

    // add a food item to the menu
    public void addItem(FoodItem item)
    // This method expects a FoodItem object to be passed into it.”
    // item = the food object someone gives me
    {
        menuItems.add(item); // stores it in the ArrayList.
    }

    // show all items on the menu
    public void displayMenu() {
        System.out.println("=== MENU ====");
        for (FoodItem item : menuItems) {
            System.out.println("[" + item.getId() + "] "
                    + item.getName()
                    + " - $" + item.getPrice()
                    + " (" + item.getCategory() + ")");
            // item.getCatagory() works differently depending on the object type.
        }
        System.out.println("____________________");
    }

    // find a food item by its ID
    public FoodItem findItemById(int id) {
        for (FoodItem item : menuItems) {
            if (item.getId() == id) {
                return item;
            }
        }
        System.out.println("Not Found !!!");
        return null; // not found
    }
    // Waiter looks up a specific dish by its number

    // getter
    public ArrayList<FoodItem> getMenuItems() {
        return menuItems;
    }

}
