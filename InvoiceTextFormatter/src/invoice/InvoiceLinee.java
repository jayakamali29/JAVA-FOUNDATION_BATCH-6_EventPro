package invoice;

public class InvoiceLinee {

    String itemName;
    int quantity;
    double price;

    public InvoiceLinee(String itemName, int quantity, double price) {
        this.itemName = itemName;
        this.quantity = quantity;
        this.price = price;
    }

    @Override
    public String toString() {
        return "Item: " + itemName +
               ", Quantity: " + quantity +
               ", Price: ₹" + price;
    }
}