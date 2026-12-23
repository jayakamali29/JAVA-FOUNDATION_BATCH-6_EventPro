package insurance;

public class Main {

    public static void main(String[] args) {

        Policy[] policies = {
            new MotorPolicy("M101", PolicyStatus.ACTIVE),
            new HealthPolicy("H101", PolicyStatus.ACTIVE),
            new TravelPolicy("T101", PolicyStatus.DRAFT),
            new MotorPolicy("M102", PolicyStatus.LAPSED),
            new HealthPolicy("H102", PolicyStatus.ACTIVE),
            new TravelPolicy("T102", PolicyStatus.ACTIVE),
            new MotorPolicy("M103", PolicyStatus.CANCELLED),
            new HomePolicy("HM101", PolicyStatus.ACTIVE)
        };

        System.out.println("INSURANCE POLICY DETAILS");

        for (Policy p : policies) {
            System.out.println(
                p.getPolicyNumber() + " | " +
                p.getStatus() + " | Premium: Rs." +
                p.calculatePremium()
            );
        }

        // 2D Array - Monthly collection by region
        int[][] collection = {
            {10000, 20000, 15000},
            {12000, 18000, 20000},
            {15000, 25000, 10000}
        };

        System.out.println("\nREGION TOTALS");

        for (int i = 0; i < collection.length; i++) {
            int total = 0;

            for (int j = 0; j < collection[i].length; j++) {
                total += collection[i][j];
            }

            System.out.println("Region " + (i + 1) + ": " + total);
        }

        // Jagged Array - Different branches per region
        int[][] branches = {
            {10000, 20000},
            {15000, 12000, 18000},
            {25000, 10000, 15000, 20000}
        };

        System.out.println("\nJAGGED ARRAY TOTALS");

        for (int i = 0; i < branches.length; i++) {
            int total = 0;

            for (int amount : branches[i]) {
                total += amount;
            }

            System.out.println("Region " + (i + 1) + ": " + total);
        }
    }
}