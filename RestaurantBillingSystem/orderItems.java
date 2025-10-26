public class orderItems{
    private menuItems item;
    private int quantity;

    public orderItems(menuItems item, int quantity) {
        this.item = item;
        this.quantity = quantity;
    }

    public menuItems getItem() {
        return item;
    }

    public int getQuantity() {
        return quantity;
    }

    /**
     * Calculates the total price for this specific item (price * quantity).
     * This logic is encapsulated within the class.
     */
    public double getTotalPrice() {
        return item.getPrice() * quantity;
    }

    @Override
    public String toString() {
        return String.format("%-20s | %-5d | $%.2f", 
            item.getName(), getQuantity(), getTotalPrice());
    }
}