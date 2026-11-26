
// this class represents a bag that can hold items. 
// It is currently empty and can be expanded with methods and properties as needed.
class Bag {
    private final Item[] slots;

    // constructor to initialize the bag with a specified capacity
    public Bag(int capacity) {
        slots = new Item[capacity]; 
    }

    // method to add an item to the bag
    public void add(Item item) throws BagFullException {
        for (int i = 0; i < slots.length; i++) {
            if (slots[i] == null) {
                slots[i] = item;
                return;
            }
        }
        throw new BagFullException("The bag is full. Cannot add more items.");
    }

    // get the item at the specified index in the bag
    public Item get(int index) {
        if (index < 0 || index >= slots.length) {
          return null; // return null if the index is out of bounds
        }
        return slots[index];
    }

    public int capacity() {
        return slots.length;
    }

    public void show() {
        System.out.println("Items in the bag:");
        for (int i = 0; i < slots.length; i++) {
            if (slots[i] != null) {
                System.out.println("Slot " + i + ": " + slots[i]);
            } else {
                System.out.println("Slot " + i + ": empty");
            }
        }
    }
}
