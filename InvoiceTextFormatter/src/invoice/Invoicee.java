package invoice;

import java.util.ArrayList;

public class Invoicee {

    int invoiceNumber;
    String customerName;
    ArrayList<InvoiceLine> items = new ArrayList<>();

    public Invoicee(int invoiceNumber, String customerName) {
        this.invoiceNumber = invoiceNumber;
        this.customerName = customerName;
    }

    public void addItem(InvoiceLine item) {
        items.add(item);
    }

    @Override
    public String toString() {
        return "Invoice Number: " + invoiceNumber +
               "\nCustomer: " + customerName +
               "\nItems:\n" + items;
    }

    public static void main(String[] args) {

        Invoicee invoice = new Invoicee(1001, "Asha");

        invoice.addItem(new InvoiceLine("Laptop", 1, 50000));
        invoice.addItem(new InvoiceLine("Mouse", 2, 500));

        System.out.println(invoice);
    }
}
