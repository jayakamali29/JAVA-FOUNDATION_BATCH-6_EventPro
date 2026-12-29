package invoice;
public class InvoiceFormatter {

    public static void main(String[] args) {

        String company = "ABC Technologies";
        int invoiceNo = 1001;

        String template = """
                ==========================================
                       ABC TECHNOLOGIES
                ==========================================
                Invoice Number : %d
                Customer       : %s
                ------------------------------------------
                ITEM             QTY       PRICE
                ------------------------------------------
                """;

        System.out.printf(template, invoiceNo, "Asha");

        String[] items = {"Laptop", "Keyboard", "Mouse"};
        int[] quantity = {1, 2, 3};
        double[] price = {50000, 1500, 500};

        double total = 0;

        for (int i = 0; i < items.length; i++) {

            double amount = quantity[i] * price[i];
            total += amount;

            System.out.printf("%-16s %3d %12s%n",
                    items[i],
                    quantity[i],
                    String.format("₹%.2f", amount));
        }

        System.out.println("------------------------------------------");
        System.out.printf("%-20s %15s%n",
                "TOTAL", String.format("₹%.2f", total));

        System.out.println("==========================================");
    }
}