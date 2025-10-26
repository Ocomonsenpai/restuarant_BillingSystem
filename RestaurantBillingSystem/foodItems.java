public class foodItems extends menuItems {
    private String category; // e.g., "Appetizer", "Main Course"

    public foodItems(String name, double price, String category) {
        // Call the constructor of the parent class (MenuItem)
        super(name, price);
        this.category = category;
    }

    // Concrete implementation of the abstract method
    @Override
    public String getTypeDescription() {
        return "Food (" + this.category + ")";
    }
}
