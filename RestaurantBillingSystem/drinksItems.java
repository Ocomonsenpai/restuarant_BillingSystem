public class drinksItems extends menuItems {
    private String size; // e.g., "Regular", "Large"

    public drinksItems(String name, double price, String size) {
        // Call the constructor of the parent class (MenuItem)
        super(name, price);
        this.size = size;
    }

    // Concrete implementation of the abstract method
    @Override
    public String getTypeDescription() {
        return "Drink (" + this.size + ")";
    }
}