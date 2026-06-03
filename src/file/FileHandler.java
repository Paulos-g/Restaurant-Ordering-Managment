package file;

import model.Order;
import model.FoodItem;

import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;

public class FileHandler {

    private static final String File_NAME = "orders.txt";
    // final: Makes it a constant. Once
    // this variable is assigned "orders.txt",
    // its value cannot be changed
    // later in the program.

    // static: Belongs to the class.

    // save an order to the file
    public void saveOrder(Order order) {

        // Why Order as a type Because Order
        // is a class you created — and in
        // Java your own classes can be used
        // as types just like int, String,
        // or double.

        try {
            FileWriter writer = new FileWriter(File_NAME, true);
            // true = append mode ON Means: Do NOT delete existing content. Add new data at
            // the end

            writer.write("Order ID: " + order.getOrder() + " ");

            for (FoodItem item : order.getItems()) {
                writer.write("  - " + item.getName() +
                        " (" + item.getCategory() + ")" +
                        " $" + item.getPrice() + " ");
            }

            writer.write("Total: $" + order.calculateTotal() + "\n");
            writer.write("--------------------------\n");

            writer.close();

            System.out.println("Order saved to file.");

        } catch (IOException e) {
            System.out.println("Error saving order: " + e.getMessage());
        }
    }

    public void readOrders() {

        // BufferedReader reads it line by line efficiently
        try {
            BufferedReader reader = new BufferedReader(new FileReader(File_NAME));

            String line;

            System.out.println("=== Saved Orders ===");

            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

            reader.close();

        } catch (IOException e) {
            System.out.println("Error reading Orders: " + e.getMessage());
        }
    }

    // delete all orders from the file
    public void deleteAllOrders() {

        try {
            FileWriter writer = new FileWriter(File_NAME, false); // false = overwrite
            writer.write("DELETED"); // clears the file
            writer.close();

            System.out.println("All orders deleted from file.");

        } catch (IOException e) {
            System.out.println("Error deleting orders: " + e.getMessage());
        }
    }
}