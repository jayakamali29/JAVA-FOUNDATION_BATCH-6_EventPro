package insurance;

public abstract class Policy {

    private String policyNumber;
    private PolicyStatus status;

    public Policy(String policyNumber, PolicyStatus status) {

        if (policyNumber == null || policyNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid Policy Number");
        }

        this.policyNumber = policyNumber;
        this.status = status;
    }

    public String getPolicyNumber() {
        return policyNumber;
    }

    public PolicyStatus getStatus() {
        return status;
    }

    public abstract double calculatePremium();
}