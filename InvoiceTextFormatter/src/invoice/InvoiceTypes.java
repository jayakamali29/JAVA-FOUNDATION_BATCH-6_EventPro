package invoice;
class RetailInvoiceData {

    String customerName;
    double amount;

    RetailInvoiceData(String customerName, double amount) {
        this.customerName = customerName;
        this.amount = amount;
    }
}

class CorporateInvoiceData {

    String companyName;
    double amount;

    CorporateInvoiceData(String companyName, double amount) {
        this.companyName = companyName;
        this.amount = amount;
    }
}

public class InvoiceTypes {

    public static void printInvoice(Object invoice) {

        if (invoice instanceof RetailInvoiceData retail) {

            System.out.println("===== RETAIL INVOICE =====");
            System.out.println("Customer: " + retail.customerName);
            System.out.println("Amount: ₹" + retail.amount);

        } else if (invoice instanceof CorporateInvoiceData corporate) {

            System.out.println("===== CORPORATE INVOICE =====");
            System.out.println("Company: " + corporate.companyName);
            System.out.println("Amount: ₹" + corporate.amount);
        }
    }

    public static void main(String[] args) {

        RetailInvoiceData retail =
                new RetailInvoiceData("Asha", 5000);

        CorporateInvoiceData corporate =
                new CorporateInvoiceData("ABC Technologies", 50000);

        printInvoice(retail);
        System.out.println();
        printInvoice(corporate);
    }
}