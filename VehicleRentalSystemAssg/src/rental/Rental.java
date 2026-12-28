package rental;

public class Rental {

    private Vehicle vehicle;
    private Customer customer;
    private int days;
    private int lateDays;

    public Rental(Vehicle vehicle, Customer customer,
                  int days, int lateDays) {

        if (vehicle == null || customer == null ||
            days <= 0 || lateDays < 0) {
            throw new IllegalArgumentException("Invalid rental details");
        }

        this.vehicle = vehicle;
        this.customer = customer;
        this.days = days;
        this.lateDays = lateDays;
    }

    public double calculateAmount() {
        return (vehicle.getDailyRate() * days)
                + vehicle.lateFee(lateDays);
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public Customer getCustomer() {
        return customer;
    }
}