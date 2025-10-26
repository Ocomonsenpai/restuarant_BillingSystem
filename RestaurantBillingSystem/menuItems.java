public abstract class menuItems {
    protected String name;
    protected double price;

    public menuItems(String name, double price) {
        this.name = name;
        this.price = price;
    }

    // Public getter for the name (Encapsulation)
    public String getName() {
        return name;
    }

    // Public getter for the price (Encapsulation)
    public double getPrice() {
        return price;
    }

    // Abstract method (Abstraction)
    // Subclasses MUST implement this method.
    public abstract String getTypeDescription();

    @Override
    public String toString() {
        // Calls the abstract method, which will be resolved by
        // the concrete subclass (Polymorphism).
        return String.format("%-20s | %s | $%.2f", 
            getName(), getTypeDescription(), getPrice());
    }
}

