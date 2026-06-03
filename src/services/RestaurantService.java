package services;

import model.Customer;
import model.FoodItem;
import model.Menu;
import model.Order;
import exception.InvalidInputException;

import java.util.ArrayList;

public class RestaurantService {
    private Menu menu; // Stores the restaurant menu
    private ArrayList<Order> orders;

    public RestaurantService() {
        // when new service created it automatically
        // creates empty menu
        // creates empty order list
        menu = new Menu();
        orders = new ArrayList<>();
    }

    // add food to the menu
    public void addToMenu(FoodItem item) {
        menu.addItem(item);
    }

    // show the menu
    public void showMenu() {
        menu.displayMenu();
    }

    // place an order
    // deeply understand this logic bebi
    public Order placeOrder(int orderId, Customer customer, ArrayList<FoodItem> selectedItems)
            throws InvalidInputException {
        if (customer.getCustName() == null || customer.getCustName().isEmpty()) {
            throw new InvalidInputException("Customer Name Cannot be Empty!!!");
        }
        if (selectedItems == null || selectedItems.isEmpty()) {
            throw new InvalidInputException("Order Must have atleast one item!!!");
        }
        Order order = new Order(orderId, selectedItems);
        orders.add(order);
        System.out.println("Order placed successfully for: " + customer.getCustName());
        return order;
    }

    // print bill for an order
    public void printBill(int orderId) {
        for (Order order : orders) {
            if (order.getOrder() == orderId) {
                System.out.println("=== BILL ===");
                System.out.println("Order ID: " + orderId);
                for (FoodItem item : order.getItems()) {
                    System.out.println(item.getName() + " - $" + item.getPrice());
                }
                System.out.println("--------------------------");
                System.out.println("Total: $" + order.calculateTotal());
                System.out.println("==========================");
                return;
            }
        }
        System.out.println("Order not found.");
    }

    // view all orders
    public void viewAllOrders() {
        if (orders.isEmpty()) {
            System.out.println("No orders yet.");
            return;
        }
        for (Order order : orders) {
            System.out.println("Order ID: " + order.getOrder() +
                    " | Total: $" + order.calculateTotal());
        }
    }

    // find a food item by ID —
    public FoodItem findItem(int id) {
        return menu.findItemById(id);
    }

}
