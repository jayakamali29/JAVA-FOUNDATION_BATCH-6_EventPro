package rental;

public class Car extends Vehicle implements Insurable {

    public Car(String number) {
        super(number, VehicleType.CAR);
    }

    @Override
    public double lateFee(int days) {
        return days * 500;
    }

    @Override
    public double calculateInsurance() {
        return 1000;
    }
}