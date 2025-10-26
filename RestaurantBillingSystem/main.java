import java.util.InputMismatchException;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
         menu menu = new menu();
        order order = new order();
        Scanner scanner = new Scanner(System.in);

        // 2. Show Menu
        menu.displayMenu();

        // 3. Take Order
        takeOrder(scanner, menu, order);

        // 4. Generate Bill
        // Use a 8% tax rate
        bill bill = new bill(order);
        bill.generateBill();

        scanner.close();
    }

    /**
     * A private helper method to encapsulate the logic of taking an order.
     */
    private static void takeOrder(Scanner scanner, menu menu, order order) {
        int itemNumber = -1;
        
        System.out.println("\n--- Please place your order ---");
        System.out.println("(Enter item number, then quantity. Enter '0' to finish.)");

        while (true) {
            try {
                // --- Get Item Number ---
                System.out.print("Enter item number (1-" + 7 + ") or 0 to finish: ");
                itemNumber = scanner.nextInt();

                // Check for finish condition
                if (itemNumber == 0) {
                    break;
                }

                // Get the corresponding MenuItem
                menuItems selectedItem = menu.getItem(itemNumber);

                if (selectedItem == null) {
                    System.out.println("Invalid item number. Please try again.");
                    continue; // Skip to the next loop iteration
                }

                // --- Get Quantity ---
                System.out.print("Enter quantity for " + selectedItem.getName() + ": ");
                int quantity = scanner.nextInt();

                if (quantity <= 0) {
                    System.out.println("Quantity must be positive. Item not added.");
                    continue;
                }

                // --- Add to Order ---
                orderItems orderItem = new orderItems(selectedItem, quantity);
                order.addItem(orderItem);
                System.out.println("Added " + quantity + " x " + selectedItem.getName());

            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter numbers only.");
                scanner.next(); // Clear the invalid input from the scanner
            }
        }
        System.out.println("--- Order taking complete ---");
    }
}
    

