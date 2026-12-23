package insurance;

public class HomePolicy extends Policy {

    public HomePolicy(String number, PolicyStatus status) {
        super(number, status);
    }

    @Override
    public double calculatePremium() {
        return 6000;
    }
}