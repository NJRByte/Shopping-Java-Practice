import java.util.Stack;

public class Basket {
    private final Stack<Item> items = new Stack<>();

    // equiv to push
    public void add(Item item) {
        items.push(item);
    }

    // equiv to pop
    public Item removeLast() {
        if (items.isEmpty()) return null;
        return items.pop();
    }

    // equiv to top
    public Item peek() {
        if (items.isEmpty()) return null;
        return items.peek();
    }

    public boolean isEmpty() { return items.isEmpty(); }

    public double total() {
        double sum = 0;
        for (Item item : items) {
            sum += item.getPrice();
        }
        return sum;
    }

    public void show() {
        if (items.isEmpty()) {
            System.out.println("The basket is empty.");
            return;
        }
        System.out.println("Items in the basket:");
        for (Item item : items) {
            System.out.println(item);
        }
    }
}
