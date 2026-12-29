package rental;

public class Bike extends Vehicle {

    public Bike(String number) {
        super(number, VehicleType.BIKE);
    }

    @Override
    public double lateFee(int days) {
        return days * 100;
    }
}