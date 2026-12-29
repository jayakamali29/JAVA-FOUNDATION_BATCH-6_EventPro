package invoice;

import java.util.List;

public class CorporateInvoice extends Invoice {

    public CorporateInvoice(String customerName, List<InvoiceLine> items) {
        super(customerName, items);
    }

    public void printCorporateFormat() {
        System.out.println("CORPORATE CUSTOMER INVOICE");
        System.out.println(generateInvoice());
    }
}