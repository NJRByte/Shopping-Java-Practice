
// this is a child class of Item
// it takes the name and price from Item 
// which must be present from interface Sellable
public class Food extends Item {
    private final int calories;

    public Food(String name, double price, int calories) {
        super(name, price);
        this.calories = calories;
    }

    public int getCalories() { return calories; }

    @Override
    protected String interactMessage() {
        return "You eat the " + getName() + ", it has " + calories + " calories.";
    }
    
}
