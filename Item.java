
// this is an abstract class
// abstract class is a class that cannot be instantiated on its own and is meant to be subclassed. It can contain abstract methods (methods without a body) that must be implemented by subclasses, as well as concrete methods (methods with a body) that can be used by subclasses.
abstract class Item implements Sellable {
    private final String name; 
    private final double price;
    private int timesUsed = 0;

public Item(String name, double price) {
    this.name = name;
    this.price = price;
}

    @Override
    public String getName() { return name; }

    @Override 
    public double getPrice() { return price; }

    public int getTimesUsed() { return timesUsed; }

    // subclasses must implement this method to define how the item is used
    protected abstract String interactMessage();

    // method to simulate interaction with the item, increments the timesUsed counter and prints the interaction message
    public void interact() {
        timesUsed++;
        System.out.println(interactMessage() + " (used " + timesUsed + " times)");
    }

    // method to provide a string representation of the item
    @Override 
    public String toString() {
        return String.format("%s: %s, Price: £%.2f, Times Used: %d", getClass().getSimpleName(), name, price, timesUsed);
    }
    
}
