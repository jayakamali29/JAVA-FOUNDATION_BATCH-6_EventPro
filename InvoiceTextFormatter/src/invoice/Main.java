package invoice;

import java.util.*;

public class Main {

    public static void main(String[] args) {

        // Create 1000 line items
        List<InvoiceLine> items = new ArrayList<>();

        for (int i = 1; i <= 1000; i++) {
            items.add(new InvoiceLine("Product " + i, 2, 100));
        }

        // Task 1: Performance comparison

        long start, end;

        start = System.nanoTime();
        String concat = "";
        for (int i = 1; i <= 1000; i++) {
            concat += "Product " + i + "\n";
        }
        end = System.nanoTime();
        long concatTime = end - start;

        start = System.nanoTime();
        StringBuilder builder = new StringBuilder();
        for (int i = 1; i <= 1000; i++) {
            builder.append("Product ").append(i).append("\n");
        }
        end = System.nanoTime();
        long builderTime = end - start;

        start = System.nanoTime();
        StringBuffer buffer = new StringBuffer();
        for (int i = 1; i <= 1000; i++) {
            buffer.append("Product ").append(i).append("\n");
        }
        end = System.nanoTime();
        long bufferTime = end - start;

        System.out.println("\nPERFORMANCE COMPARISON");
        System.out.println("String:        " + concatTime + " ns");
        System.out.println("StringBuilder: " + builderTime + " ns");
        System.out.println("StringBuffer:  " + bufferTime + " ns");


        // Task 2: Invoice formatting

        RetailInvoice retail =
                new RetailInvoice("Asha", items);

        System.out.println("\n" + retail.generateInvoice());


        // Text block and String.format examples

        String template = """
                INVOICE SUMMARY
                Customer: %s
                Total: ₹%.2f
                """;

        System.out.printf(template, "Asha", retail.getTotal());


        // Task 3: toString and logging

        System.out.println("\nOBJECT LOGGING");
        System.out.println(retail);

        System.out.println(items.get(0));


        // Task 4: Static and final

        System.out.println("\nTAX RATE: " + Invoice.TAX_RATE);


        // Task 5: instanceof pattern matching

        Invoice invoice = retail;

        if (invoice instanceof RetailInvoice r) {
            r.printRetailFormat();

        } else if (invoice instanceof CorporateInvoice c) {
            c.printCorporateFormat();
        }

        CorporateInvoice corporate =
                new CorporateInvoice("ABC Technologies", items);

        Invoice secondInvoice = corporate;

        if (secondInvoice instanceof CorporateInvoice c) {
            c.printCorporateFormat();
        }
    }
}