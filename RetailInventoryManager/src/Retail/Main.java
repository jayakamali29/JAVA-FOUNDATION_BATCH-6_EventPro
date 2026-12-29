package Retail;


import java.util.*;

public class Main {

    public static void main(String[] args) {

        // 1. HashMap inventory
        HashMap<String, Product> inventory = new HashMap<>();

        Product p1 = new Product("P101", "Laptop", "Electronics", 5);
        Product p2 = new Product("P102", "Mouse", "Electronics", 20);
        Product p3 = new Product("P103", "Keyboard", "Electronics", 3);
        Product p4 = new Product("P104", "Shirt", "Clothing", 15);
        Product p5 = new Product("P105", "Shoes", "Clothing", 8);

        inventory.put(p1.getSku(), p1);
        inventory.put(p2.getSku(), p2);
        inventory.put(p3.getSku(), p3);
        inventory.put(p4.getSku(), p4);
        inventory.put(p5.getSku(), p5);

        System.out.println("INVENTORY:");
        inventory.values().forEach(System.out::println);

        // Add product
        Product p6 = new Product("P106", "Watch", "Accessories", 12);
        inventory.put(p6.getSku(), p6);

        // Update stock
        inventory.get("P101").setStock(10);

        // Remove product
        inventory.remove("P105");

        // Low stock listing
        System.out.println("\nLOW STOCK PRODUCTS:");
        inventory.values().stream()
            .filter(p -> p.getStock() < 10)
            .forEach(System.out::println);


        // 2. Comparable sorting
        List<Product> products = new ArrayList<>(inventory.values());

        Collections.sort(products);

        System.out.println("\nCOMPARABLE SORTING:");
        products.forEach(System.out::println);

        // Comparator: sort by name
        products.sort(Comparator.comparing(Product::getName));

        System.out.println("\nCOMPARATOR - NAME:");
        products.forEach(System.out::println);

        // Comparator: stock descending
        products.sort(Comparator.comparingInt(Product::getStock).reversed());

        System.out.println("\nCOMPARATOR - STOCK DESCENDING:");
        products.forEach(System.out::println);


        // 3. ArrayDeque recent activity log
        ArrayDeque<String> activity = new ArrayDeque<>();

        for (int i = 1; i <= 12; i++) {
            activity.addLast("Stock movement " + i);

            if (activity.size() > 10) {
                activity.removeFirst();
            }
        }

        System.out.println("\nRECENT 10 ACTIVITIES:");
        activity.forEach(System.out::println);


        // 4. Generic Repository
        Repository<Product> productRepo = new Repository<>();
        productRepo.add(p1);
        productRepo.add(p2);

        Repository<Supplier> supplierRepo = new Repository<>();
        supplierRepo.add(new Supplier(1, "ABC Suppliers"));
        supplierRepo.add(new Supplier(2, "XYZ Suppliers"));

        System.out.println("\nPRODUCT REPOSITORY:");
        productRepo.getAll().forEach(System.out::println);

        System.out.println("\nSUPPLIER REPOSITORY:");
        supplierRepo.getAll().forEach(System.out::println);


        // 5. Autoboxing and Integer cache
        int num = 100;

        Integer a = num;  // Autoboxing
        Integer b = 100;

        System.out.println("\nAUTOBOXING:");
        System.out.println(a);

        System.out.println("\nINTEGER CACHE:");
        System.out.println(a == b);

        Integer x = 200;
        Integer y = 200;

        System.out.println("\n== VS EQUALS:");
        System.out.println(x == y);
        System.out.println(x.equals(y));
    }
}
