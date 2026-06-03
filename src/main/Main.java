package main;

import exception.InvalidInputException;
import file.FileHandler;
import model.Customer;
import model.Drink;
import model.FoodItem;
import model.MainCourse;
import services.RestaurantService;

import java.util.ArrayList;
import java.util.Scanner; // to 

public class Main {
    static int nextOrderId = 1;

    public static void main(String[] args) {

        RestaurantService service = new RestaurantService();
        FileHandler fileHandler = new FileHandler(); //
        Scanner scanner = new Scanner(System.in);

        // add some food items to the menu
        service.addToMenu(new MainCourse(1, "Pizza", 9.99));
        service.addToMenu(new MainCourse(2, "Burger", 5.99));
        service.addToMenu(new MainCourse(3, "Pasta", 7.99));
        service.addToMenu(new Drink(4, "Coke", 1.50));
        service.addToMenu(new Drink(5, "Water", 1.00));

        int choice = 0;

        while (choice != 5) {
            System.out.println("========== WELCOME TO OUR RESTAURANT =========");
            System.out.println("==========WHERE COMFORT MEETS LUXURY=========");
            System.out.println("\n====== RESTAURANT MENU ======");
            System.out.println("1. View Menu");
            System.out.println("2. Place Order");
            System.out.println("3. Print Bill");
            System.out.println("4. View Saved Orders");
            System.out.println("5. Delet all orders");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {

                    case 1:
                        service.showMenu();
                        break;

                    case 2:
                        // get customer name
                        System.out.print("Enter your name: ");
                        String name = scanner.nextLine();

                        // validate customer name immediately
                        if (name == null || name.trim().isEmpty() || (name.matches(".*\\d.*"))) {
                            System.out.println("Error: Customer Name Cannot be Empty and cannot contain Numbers!!!");
                            break;
                        }

                        Customer customer = new Customer(name);

                        // show menu and let customer pick items
                        service.showMenu();
                        ArrayList<FoodItem> selectedItems = new ArrayList<>(); // created selected item array list.
                        // This list will store all food chosen by the customer.
                        System.out.println("Enter item IDs one by one. Type 0 when done.");

                        while (true) { // keep asking untill break is commited
                            System.out.print("Enter item ID: ");
                            int itemId = Integer.parseInt(scanner.nextLine());
                            if (itemId == 0)
                                break;

                            FoodItem found = service.findItem(itemId);// The method searches menu items.
                            if (found != null) {
                                selectedItems.add(found);
                                System.out.println(found.getName() + " added!");
                            } else {
                                System.out.println("Item not found.");
                            }
                        }

                        // place the order
                        try {
                            int orderId = nextOrderId++;
                            var order = service.placeOrder(orderId, customer, selectedItems);
                            fileHandler.saveOrder(order);
                        } catch (InvalidInputException e) {
                            System.out.println("Error: " + e.getMessage());
                        }
                        break;

                    case 3:
                        System.out.print("Enter Order ID: ");
                        int orderId = Integer.parseInt(scanner.nextLine());
                        service.printBill(orderId);
                        break;

                    case 4:
                        fileHandler.readOrders();
                        break;

                    case 5:
                        fileHandler.deleteAllOrders();
                        break;

                    case 6:
                        System.out.println("Thank you for choosing us!!!");
                        System.out.println("========== WHERE COMFORT MEETS LUXURY=========");

                        break;

                    default:
                        System.out.println("Invalid choice. Try again.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }

        scanner.close();
    }
}