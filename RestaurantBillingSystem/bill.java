import java.util.List;

/**
 * Bill.java
 * * This class is responsible for the single task of generating a bill.
 * It encapsulates the Order and the tax calculation logic.
 */
public class bill {
    private order  order;
  

    public bill(order order) {
        this.order = order;
        
    }

    /**
     * Public method that generates and prints the entire bill.
     * All calculation logic is handled internally.
     */
    public void generateBill() {
        List<orderItems> items = order.getOrderItems();
        
        if (items.isEmpty()) {
            System.out.println("No items in the order. No bill to generate.");
            return;
        }

        System.out.println("\n========== YOUR BILL ==========");
        System.out.println(String.format("%-20s | %-5s | %s", "Item", "Qty", "Total"));
        System.out.println("---------------------------------");
        
        for (orderItems item : items) {
            System.out.println(items.toString());
        }
        
        System.out.println("---------------------------------");

        double subtotal = order.calculateSubtotal();
        double total = subtotal;

        System.out.println(String.format("%-27s $%.2f", "Subtotal:", subtotal));
        System.out.println("---------------------------------");
        System.out.println(String.format("%-27s $%.2f", "GRAND TOTAL:", total));
        System.out.println("=================================");
        System.out.println("Thank you for dining with us!");
    }
}

