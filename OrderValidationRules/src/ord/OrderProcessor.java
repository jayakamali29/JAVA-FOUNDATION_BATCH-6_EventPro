package ord;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.NoSuchElementException;
import java.util.function.Function;
import java.util.function.BiFunction;
import java.util.function.UnaryOperator;

public class OrderProcessor {

    // Function: Calculate 10% discount
    static Function<Order, Double> discount =
            order -> order.getAmount() * 0.10;

    // BiFunction: Subtract discount from amount
    static BiFunction<Double, Double, Double> payableAmount =
            (amount, discountAmount) -> amount - discountAmount;

    // UnaryOperator: Add 18% tax
    static UnaryOperator<Double> addTax =
            amount -> amount + (amount * 0.18);

    // Optional: Find order by ID
    static Optional<Order> findOrderById(List<Order> orders, int id) {
        return orders.stream()
                .filter(order -> order.getOrderId() == id)
                .findFirst();
    }

    public static void main(String[] args) {

        List<Order> orders = List.of(
            new Order(101, 2000, "600001", 10,
                    LocalDate.now().plusDays(5), "UPI", "Retail"),

            new Order(102, 3000, "600002", 5,
                    LocalDate.now().plusDays(5), "CARD", "Retail")
        );

        System.out.println("PAYABLE AMOUNT:");

        for (Order order : orders) {

            double discountAmount = discount.apply(order);

            double amountAfterDiscount =
                    payableAmount.apply(order.getAmount(), discountAmount);

            double finalAmount = addTax.apply(amountAfterDiscount);

            System.out.println("Order ID: " + order.getOrderId());
            System.out.println("Original Amount: " + order.getAmount());
            System.out.println("Discount: " + discountAmount);
            System.out.println("Final Amount with Tax: " + finalAmount);
            System.out.println();
        }

        // Optional with map()
        System.out.println("SEARCH ORDER:");

        Optional<Order> result = findOrderById(orders, 101);

        String orderDetails = result
                .map(Order::toString)
                .orElse("Order not found");

        System.out.println(orderDetails);

        // Optional with orElse()
        double amount = findOrderById(orders, 999)
                .map(Order::getAmount)
                .orElse(0.0);

        System.out.println("Amount: " + amount);

        // Optional with orElseThrow()
        try {
            Order foundOrder = findOrderById(orders, 102)
                    .orElseThrow(() ->
                            new NoSuchElementException("Order not found"));

            System.out.println("Found: " + foundOrder);

        } catch (NoSuchElementException e) {
            System.out.println(e.getMessage());
        }

        // Anonymous inner class
        Runnable oldWay = new Runnable() {
            @Override
            public void run() {
                System.out.println("Processing order using anonymous class");
            }
        };

        oldWay.run();

        // Lambda expression
        Runnable newWay = () ->
                System.out.println("Processing order using lambda");

        newWay.run();

        // Effectively final variable
        int batchNumber = 10;

        Runnable task = () ->
                System.out.println("Batch Number: " + batchNumber);

        task.run();
    }
}