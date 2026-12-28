package ord;

import java.time.LocalDate;

public class Order {
    private int orderId;
    private double amount;
    private String pincode;
    private int stock;
    private LocalDate couponExpiry;
    private String paymentMode;
    private String orderType;

    public Order(int orderId, double amount, String pincode, int stock,
                 LocalDate couponExpiry, String paymentMode, String orderType) {
        this.orderId = orderId;
        this.amount = amount;
        this.pincode = pincode;
        this.stock = stock;
        this.couponExpiry = couponExpiry;
        this.paymentMode = paymentMode;
        this.orderType = orderType;
    }

    public int getOrderId() {
        return orderId;
    }

    public double getAmount() {
        return amount;
    }

    public String getPincode() {
        return pincode;
    }

    public int getStock() {
        return stock;
    }

    public LocalDate getCouponExpiry() {
        return couponExpiry;
    }

    public String getPaymentMode() {
        return paymentMode;
    }

    public String getOrderType() {
        return orderType;
    }

    @Override
    public String toString() {
        return "Order ID: " + orderId + ", Amount: " + amount
                + ", Payment: " + paymentMode;
    }
}