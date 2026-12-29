package invoice;

public class InvoicePerformance {

    public static void main(String[] args) {

        int items = 1000;

        // String concatenation
        long start = System.nanoTime();

        String invoice = "";

        for (int i = 1; i <= items; i++) {
            invoice += "Item " + i + " - Rs.100\n";
        }

        long stringTime = System.nanoTime() - start;

        // StringBuilder
        start = System.nanoTime();

        StringBuilder sb = new StringBuilder();

        for (int i = 1; i <= items; i++) {
            sb.append("Item ").append(i).append(" - Rs.100\n");
        }

        long builderTime = System.nanoTime() - start;

        // StringBuffer
        start = System.nanoTime();

        StringBuffer sf = new StringBuffer();

        for (int i = 1; i <= items; i++) {
            sf.append("Item ").append(i).append(" - Rs.100\n");
        }

        long bufferTime = System.nanoTime() - start;

        System.out.println("INVOICE PERFORMANCE COMPARISON");
        System.out.println("--------------------------------------");
        System.out.printf("%-20s %15s%n", "Method", "Time (ns)");
        System.out.println("--------------------------------------");

        System.out.printf("%-20s %15d%n", "String", stringTime);
        System.out.printf("%-20s %15d%n", "StringBuilder", builderTime);
        System.out.printf("%-20s %15d%n", "StringBuffer", bufferTime);

    }
}