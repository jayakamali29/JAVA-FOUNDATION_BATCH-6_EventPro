package rental;

public class Van extends Vehicle implements Insurable {

    public Van(String number) {
        super(number, VehicleType.VAN);
    }

    @Override
    public double lateFee(int days) {
        return days * 800;
    }

    @Override
    public double calculateInsurance() {
        return 2000;
    }
}