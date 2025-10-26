import java.util.ArrayList;
import java.util.List;

/**
 * Order.java
 * * This class demonstrates Encapsulation.
 * It manages a private list of OrderItems.
 * All logic for adding items and calculating the subtotal
 * is encapsulated within this class.
 */
public class order {
    private List<orderItems> orderItems;

    public order() {
        this.orderItems = new ArrayList<>();
    }

    /**
     * Public method to add an item to the order.
     * Hides the internal list implementation.
     */
    public void addItem(orderItems item) {
        orderItems.add(item);
    }
    
    public List<orderItems> getOrderItems() {
        return orderItems;
    }

    /**
     * Encapsulated logic to calculate the order's subtotal.
     */
    public double calculateSubtotal() {
        double subtotal = 0.0;
        for (orderItems item : orderItems) {
            subtotal += item.getTotalPrice();
        }
        return subtotal;
    }
}