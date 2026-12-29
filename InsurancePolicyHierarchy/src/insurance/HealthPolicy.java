package insurance;

public class HealthPolicy extends Policy {

    public HealthPolicy(String number, PolicyStatus status) {
        super(number, status);
    }

    @Override
    public double calculatePremium() {
        return 8000;
    }
}