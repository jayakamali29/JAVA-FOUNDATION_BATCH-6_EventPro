package invoice;

public class InvoiceLine {

    private String itemName;
    private int quantity;
    private double price;

    public InvoiceLine(String itemName, int quantity, double price) {
        this.itemName = itemName;
        this.quantity = quantity;
        this.price = price;
    }

    public double getAmount() {
        return quantity * price;
    }

    @Override
    public String toString() {
        return String.format("%-20s %5d %10.2f %10.2f",
                itemName, quantity, price, getAmount());
    }
}