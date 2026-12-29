package invoice;

import java.util.List;

public class Invoice {

    private static int counter;

    static {
        counter = 1000;
        System.out.println("Invoice System Initialized");
    }

    public static final double TAX_RATE = 0.18;

    protected int invoiceNumber;
    protected String customerName;
    protected List<InvoiceLine> items;

    public Invoice(String customerName, List<InvoiceLine> items) {
        this.invoiceNumber = ++counter;
        this.customerName = customerName;
        this.items = items;
    }

    public double getSubtotal() {
        return items.stream()
                .mapToDouble(InvoiceLine::getAmount)
                .sum();
    }

    public double getTax() {
        return getSubtotal() * TAX_RATE;
    }

    public double getTotal() {
        return getSubtotal() + getTax();
    }

    public String generateInvoice() {

        StringBuilder sb = new StringBuilder();

        sb.append("""
                ==============================================
                           TRAINING INVOICE
                ==============================================
                """);

        sb.append(String.format("Invoice No : %d%n", invoiceNumber));
        sb.append(String.format("Customer   : %s%n", customerName));

        sb.append("----------------------------------------------\n");

        sb.append(String.format("%-20s %5s %10s %10s%n",
                "Item", "Qty", "Price", "Amount"));

        sb.append("----------------------------------------------\n");

        for (InvoiceLine item : items) {
            sb.append(item).append("\n");
        }

        sb.append("----------------------------------------------\n");

        sb.append(String.format("Subtotal : ₹%.2f%n", getSubtotal()));
        sb.append(String.format("Tax (18%%): ₹%.2f%n", getTax()));
        sb.append(String.format("Total    : ₹%.2f%n", getTotal()));

        sb.append("==============================================\n");

        return sb.toString();
    }

    @Override
    public String toString() {
        return "Invoice{invoiceNumber=" + invoiceNumber
                + ", customerName='" + customerName
                + "', total=" + getTotal() + "}";
    }
}