import java.util.ArrayList;
import java.util.List;

/**
 * Menu.java
 * * This class demonstrates Encapsulation.
 * It holds a private list of MenuItems and provides public
 * methods to interact with that list, hiding the internal details.
 */
public class menu {
    // The list of items is private, encapsulating the menu's state.
    private List<menuItems> items;

    public menu() {
        this.items = new ArrayList<>();
        // Populate the menu with concrete FoodItem and DrinkItem objects
        items.add(new foodItems("Burger", 12.99, "Main Course"));
        items.add(new foodItems("Fries", 4.50, "Appetizer"));
        items.add(new foodItems("Salad", 8.99, "Appetizer"));
        items.add(new foodItems("Steak", 24.99, "Main Course"));
        items.add(new drinksItems("Soda", 2.50, "Regular"));
        items.add(new drinksItems("Beer", 6.00, "Regular"));
        items.add(new drinksItems("Water", 1.00, "Bottle"));
    }

    /**
     * Public method to display the menu.
     * The calling code doesn't need to know how the menu is stored.
     */
    public void displayMenu() {
        System.out.println("==================== MENU ====================");
        System.out.println(String.format("%-4s | %-20s | %-17s | %s", "No.", "Name", "Type", "Price"));
        System.out.println("----------------------------------------------");
        for (int i = 0; i < items.size(); i++) {
            // (i + 1) for a 1-based menu number
            System.out.println(String.format("%-4d | %s", (i + 1), items.get(i).toString()));
        }
        System.out.println("==============================================");
    }

    /**
     * Public method to get an item by its 1-based index.
     * Includes error handling.
     */
    public menuItems getItem(int index) {
        if (index > 0 && index <= items.size()) {
            return items.get(index - 1); // Convert 1-based to 0-based index
        }
        return null;
    }
}
