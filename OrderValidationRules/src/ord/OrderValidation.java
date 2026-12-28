package ord;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;

public class OrderValidation {

    // Rule 1: Amount must be greater than zero
    static Predicate<Order> amountValid =
            order -> order.getAmount() > 0;

    // Rule 2: Pincode must contain exactly 6 digits
    static Predicate<Order> pincodeValid =
            order -> order.getPincode() != null
                    && order.getPincode().matches("\\d{6}");

    // Rule 3: Stock must be available
    static Predicate<Order> stockAvailable =
            order -> order.getStock() > 0;

    // Rule 4: Coupon must not be expired
    static Predicate<Order> couponValid =
            order -> order.getCouponExpiry() != null
                    && !order.getCouponExpiry().isBefore(LocalDate.now());

    // Rule 5: Payment mode must be allowed
    static Predicate<Order> paymentValid =
            order -> Set.of("UPI", "CARD", "COD")
                    .contains(order.getPaymentMode());

    // Combine predicates using AND
    static Predicate<Order> validOrder =
            amountValid
                    .and(pincodeValid)
                    .and(stockAvailable)
                    .and(couponValid)
                    .and(paymentValid);

    public static void main(String[] args) {

        List<Order> orders = List.of(
            new Order(101, 2000, "600001", 10,
                    LocalDate.now().plusDays(5), "UPI", "Retail"),

            new Order(102, -500, "600002", 5,
                    LocalDate.now().plusDays(5), "CARD", "Retail"),

            new Order(103, 1500, "1234", 5,
                    LocalDate.now().plusDays(5), "UPI", "Retail"),

            new Order(104, 3000, "600004", 0,
                    LocalDate.now().plusDays(5), "COD", "Retail"),

            new Order(105, 2500, "600005", 5,
                    LocalDate.now().minusDays(2), "UPI", "Retail"),

            new Order(106, 4000, "600006", 5,
                    LocalDate.now().plusDays(5), "CHEQUE", "Retail"),

            new Order(107, 5000, "600007", 8,
                    LocalDate.now().plusDays(3), "CARD", "Corporate"),

            new Order(108, 1000, "600008", 2,
                    LocalDate.now().plusDays(5), "COD", "Retail"),

            new Order(109, 0, "600009", 5,
                    LocalDate.now().plusDays(5), "UPI", "Retail"),

            new Order(110, 3500, "600010", 7,
                    LocalDate.now().plusDays(10), "UPI", "Retail")
        );

        System.out.println("VALID ORDERS:");

        orders.stream()
                .filter(validOrder)
                .forEach(System.out::println);

        // OR example: UPI, CARD, COD OR GIFT_CARD
        Predicate<Order> paymentWithGiftCard =
                paymentValid.or(order ->
                        "GIFT_CARD".equals(order.getPaymentMode()));

        System.out.println("\nPAYMENT ACCEPTED (INCLUDING GIFT_CARD):");

        orders.stream()
                .filter(paymentWithGiftCard)
                .forEach(System.out::println);

        // NEGATE example: invalid orders
        Predicate<Order> invalidOrder = validOrder.negate();

        System.out.println("\nINVALID ORDERS:");

        orders.stream()
                .filter(invalidOrder)
                .forEach(System.out::println);
    }
}