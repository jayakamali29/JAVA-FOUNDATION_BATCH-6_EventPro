package Sale;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.*;
import java.util.stream.Collectors;

public class SalesAnalytics {

    public static void main(String[] args) {

        List<Order> orders = Arrays.asList(

            new Order(1, "Arun", "Electronics", "South",
                    "Chennai", 5000, LocalDate.of(2026, 1, 10)),

            new Order(2, "Priya", "Clothing", "South",
                    "Coimbatore", 2000, LocalDate.of(2026, 1, 15)),

            new Order(3, "Arun", "Electronics", "South",
                    "Chennai", 3000, LocalDate.of(2026, 2, 5)),

            new Order(4, "Kumar", "Furniture", "North",
                    "Delhi", 8000, LocalDate.of(2026, 2, 20)),

            new Order(5, "Priya", "Clothing", "South",
                    "Coimbatore", 4000, LocalDate.of(2026, 3, 12)),

            new Order(6, "Ravi", "Electronics", "North",
                    "Delhi", 6000, LocalDate.of(2026, 3, 18))
        );

        // 1. Revenue per category

        Map<String, Double> revenue =
            orders.stream()
            .collect(Collectors.groupingBy(
                Order::getCategory,
                Collectors.summingDouble(Order::getPrice)
            ));

        System.out.println("Revenue per Category: " + revenue);


        // 2. Top N customers

        int n = 2;

        Map<String, Double> customerSales =
            orders.stream()
            .collect(Collectors.groupingBy(
                Order::getCustomer,
                Collectors.summingDouble(Order::getPrice)
            ));

        System.out.println("Top Customers:");

        customerSales.entrySet().stream()
            .sorted(Map.Entry.<String, Double>
                comparingByValue().reversed())
            .limit(n)
            .forEach(System.out::println);


        // 3. Partition high and low value orders

        Map<Boolean, List<Order>> partition =
            orders.stream()
            .collect(Collectors.partitioningBy(
                order -> order.getPrice() >= 5000
            ));

        System.out.println("High Value Orders: "
                + partition.get(true).size());

        System.out.println("Low Value Orders: "
                + partition.get(false).size());


        // 4. Month-wise sales

        Map<YearMonth, Double> monthlySales =
            orders.stream()
            .collect(Collectors.groupingBy(
                order -> YearMonth.from(order.getOrderDate()),
                TreeMap::new,
                Collectors.summingDouble(Order::getPrice)
            ));

        System.out.println("Monthly Sales: " + monthlySales);


        // 5. Repeat customers

        Map<String, Long> customerCount =
            orders.stream()
            .collect(Collectors.groupingBy(
                Order::getCustomer,
                Collectors.counting()
            ));

        System.out.println("Repeat Customers:");

        customerCount.entrySet().stream()
            .filter(entry -> entry.getValue() > 1)
            .forEach(System.out::println);


        // 6. Average basket value

        double averageBasket =
            orders.stream()
            .mapToDouble(Order::getPrice)
            .average()
            .orElse(0);

        System.out.println("Average Basket: " + averageBasket);


        // 7. Multi-level grouping: Region -> City -> Order count

        Map<String, Map<String, Long>> regionCity =
            orders.stream()
            .collect(Collectors.groupingBy(
                Order::getRegion,
                Collectors.groupingBy(
                    Order::getCity,
                    Collectors.counting()
                )
            ));

        System.out.println("Region and City Orders: " + regionCity);


        // 8. toMap with merge function

        Map<String, Double> categoryMap =
            orders.stream()
            .collect(Collectors.toMap(
                Order::getCategory,
                Order::getPrice,
                Double::sum
            ));

        System.out.println("Category Map: " + categoryMap);


        // 9. Data quality validation

        System.out.println("Data Quality Check:");

        List<Order> validOrders = new ArrayList<>();

        for (Order order : orders) {
            try {
                if (Double.isNaN(order.getPrice())) {
                    throw new DataQualityException(
                        "Missing price for Order ID: "
                        + order.getOrderId()
                    );
                }

                validOrders.add(order);

            } catch (DataQualityException e) {
                System.out.println(e.getMessage());
            }
        }

        double validRevenue =
            validOrders.stream()
            .mapToDouble(Order::getPrice)
            .sum();

        System.out.println("Valid Revenue: " + validRevenue);
        System.out.println("Pipeline continues for valid records.");
    }
}