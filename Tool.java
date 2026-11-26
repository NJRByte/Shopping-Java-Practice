
// this is a child class of Item
public class Tool extends Item {
    
    public Tool(String name, double price) {
        super(name, price);
    }

    @Override
    protected String interactMessage() {
        return "You use the " + getName() + ".";

    }
}
