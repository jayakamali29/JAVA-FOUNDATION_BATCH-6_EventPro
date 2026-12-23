package insurance;

public class TravelPolicy extends Policy {

    public TravelPolicy(String number, PolicyStatus status) {
        super(number, status);
    }

    @Override
    public double calculatePremium() {
        return 3000;
    }
}