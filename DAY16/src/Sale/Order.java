package Sale;

import java.time.LocalDate;

public class Order {

    private int orderId;
    private String customer;
    private String category;
    private String region;
    private String city;
    private double price;
    private LocalDate orderDate;

    public Order(int orderId, String customer,
                 String category, String region,
                 String city, double price,
                 LocalDate orderDate) {

        this.orderId = orderId;
        this.customer = customer;
        this.category = category;
        this.region = region;
        this.city = city;
        this.price = price;
        this.orderDate = orderDate;
    }

    public int getOrderId() { return orderId; }
    public String getCustomer() { return customer; }
    public String getCategory() { return category; }
    public String getRegion() { return region; }
    public String getCity() { return city; }
    public double getPrice() { return price; }
    public LocalDate getOrderDate() { return orderDate; }
}