public class Item {
    // Item's attributes
    double price;
    String name;
    
    // Construct the items
    public Item(String n, double p) {
        this.name = n;
        this.price = p;
    }

    // Double returning method named getPrice that returns the Price.
    public double getPrice() {
        return this.price;
    }
    // String returning method named getName that returns the Name.
    public String getName() {
        return this.name;
    }
}