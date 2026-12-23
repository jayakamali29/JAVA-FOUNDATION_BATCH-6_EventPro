package insurance;

public class MotorPolicy extends Policy {

    public MotorPolicy(String number, PolicyStatus status) {
        super(number, status);
    }

    @Override
    public double calculatePremium() {
        return 5000;
    }
}