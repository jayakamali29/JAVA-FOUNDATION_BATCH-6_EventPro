package invoice;

public class InvoiceManager {

    // Static counter shared by all objects
    static int invoiceCounter;

    // Final tax rate
    final double TAX_RATE = 0.18;

    // Static initializer block
    static {
        invoiceCounter = 1000;
        System.out.println("Invoice System Initialized");
    }

    // Generate invoice number
    public int generateInvoiceNumber() {
        return ++invoiceCounter;
    }

    public void displayTax(double amount) {
        double tax = amount * TAX_RATE;

        System.out.println("Amount: ₹" + amount);
        System.out.println("Tax: ₹" + tax);
        System.out.println("Total: ₹" + (amount + tax));
    }

    public static void main(String[] args) {

        InvoiceManager obj = new InvoiceManager();

        System.out.println("Invoice Number: " + obj.generateInvoiceNumber());
        System.out.println("Invoice Number: " + obj.generateInvoiceNumber());

        obj.displayTax(1000);
    }
}