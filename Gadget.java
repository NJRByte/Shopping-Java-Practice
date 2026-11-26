
// this is a child class of Item
public class Gadget extends Item {
    private boolean on = false;

    public Gadget(String name, double price) {
        super(name, price);
    }

    @Override 
    protected String interactMessage() {
        on = !on; // toggle the state of the gadget
        return "You " + (on ? "turn on" : "turn off") + " the " + getName() + ".";
    }
    
}
