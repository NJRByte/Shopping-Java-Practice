
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ShopPractice {
    private static final List<Item> stock = new ArrayList<>();
    private static final Basket basket = new Basket();
    private static final Bag bag = new Bag(3);
    private static final Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        // Polymorphism: List<Item> holds Food, Tool and Gadget objects
        stock.add(new Food("Sausage Roll", 1.50, 330));
        stock.add(new Tool("Screwdriver", 4.99));
        stock.add(new Gadget("Torch", 7.25));
        stock.add(new Food("Apple", 0.60, 80));

        boolean running = true;
        while (running) {
            printMenu();
            String choice = in.nextLine().trim();

            switch (choice) {
                case "1" -> showStock();
                case "2" -> addToBasket();
                case "3" -> { System.out.println("Basket (top first):"); basket.show(); }
                case "4" -> undoLast();
                case "5" -> checkout();
                case "6" -> { System.out.println("Bag:"); bag.show(); }
                case "7" -> interactWithBagItem();
                case "0" -> running = false;
                default -> System.out.println("Not an option.");
            }
        }
        System.out.println("Bye!");
    }

    static void printMenu() {
        System.out.println("\n1 Shop stock   2 Add to basket   3 View basket");
        System.out.println("4 Undo last add   5 Checkout to bag   6 View bag");
        System.out.println("7 Use an item in bag   0 Quit");
        System.out.print("> ");
    }

    static void showStock() {
        for (int i = 0; i < stock.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + stock.get(i));
        }
    }

    static void addToBasket() {
        showStock();
        System.out.print("Item number: ");
        try {
            int n = Integer.parseInt(in.nextLine().trim());
            Item chosen = stock.get(n - 1);
            basket.add(chosen);
            System.out.println("Added " + chosen.getName());
        } catch (NumberFormatException e) {
            System.out.println("That wasn't a number.");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("No such item.");
        }
    }

    static void undoLast() {
        Item removed = basket.removeLast();
        System.out.println(removed == null ? "Nothing to remove." : "Removed " + removed.getName());
    }

    static void checkout() {
        if (basket.isEmpty()) {
            System.out.println("Basket is empty.");
            return;
        }
        System.out.printf("Paying £%.2f%n", basket.total());
        // Move items from the stack into the array
        while (!basket.isEmpty()) {
            Item next = basket.peek();
            try {
                bag.add(next);
                basket.removeLast();      // only remove once it's safely in the bag
            } catch (BagFullException e) {
                System.out.println(e.getMessage() + " Leaving the rest in your basket.");
                break;
            }
        }
    }

    static void interactWithBagItem() {
        bag.show();
        System.out.print("Slot number: ");
        try {
            int n = Integer.parseInt(in.nextLine().trim());
            Item item = bag.get(n - 1);
            if (item == null) {
                System.out.println("Nothing there.");
            } else {
                item.interact();          // Food/Tool/Gadget each behave differently
            }
        } catch (NumberFormatException e) {
            System.out.println("That wasn't a number.");
        }
    }
}