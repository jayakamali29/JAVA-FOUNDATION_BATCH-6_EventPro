package invoice;

import java.util.List;

public class RetailInvoice extends Invoice {

    public RetailInvoice(String customerName, List<InvoiceLine> items) {
        super(customerName, items);
    }

    public void printRetailFormat() {
        System.out.println("RETAIL CUSTOMER INVOICE");
        System.out.println(generateInvoice());
    }
}