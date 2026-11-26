
// this is an interface
// requires implementing classes to provide methods for getting the name and price of a sellable item
interface Sellable {
    String getName();
    double getPrice();

    // default method to return a formatted price tag for the sellable item
    default String priceTag() {
        return String.format("£%.2f", getPrice());
    }
}
