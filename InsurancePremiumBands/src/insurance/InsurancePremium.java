
package insurance;

import java.util.List;

public class InsurancePremium {

    static class Applicant {
        String name;
        int age;
        double weight;
        double height;
        boolean smoker;
        int term;

        Applicant(String name, int age, double weight,
                  double height, boolean smoker, int term) {
            this.name = name;
            this.age = age;
            this.weight = weight;
            this.height = height;
            this.smoker = smoker;
            this.term = term;
        }
    }

    static double getBasePremium(int age, int term) {

        Object ageValue = age;

        return switch (ageValue) {
            case Integer a when a < 30 -> term == 10 ? 5000 : 6000;
            case Integer a when a < 40 -> term == 10 ? 7000 : 8000;
            case Integer a when a < 50 -> term == 10 ? 9000 : 10000;
            case Integer a when a < 60 -> term == 10 ? 11000 : 12000;
            default -> 15000;
        };
    }

    public static void main(String[] args) {

        List<Applicant> applicants = List.of(
            new Applicant("Arun", 25, 65, 1.70, false, 10),
            new Applicant("Priya", 32, 70, 1.65, true, 15),
            new Applicant("Kumar", 45, 85, 1.75, false, 20),
            new Applicant("Divya", 28, 55, 1.60, false, 10),
            new Applicant("Rahul", 52, 90, 1.72, true, 15),
            new Applicant("Meena", 38, 68, 1.62, false, 20),
            new Applicant("Vijay", 65, 75, 1.70, false, 10),
            new Applicant("Anu", 30, 60, 1.58, true, 15)
        );

        System.out.println("INSURANCE PREMIUM REPORT");
    

        batch:
        for (Applicant a : applicants) {

            if (a.age < 18 || a.age > 65 ||
                (a.term != 10 && a.term != 15 && a.term != 20)) {
                System.out.println("Ineligible Applicant: " + a.name);
                break batch;
            }

            double bmi = a.weight / (a.height * a.height);

            String category;
            double loading;

            if (bmi < 18.5) {
                category = "Underweight";
                loading = 5;
            } else if (bmi < 25) {
                category = "Normal";
                loading = 0;
            } else if (bmi < 30) {
                category = "Overweight";
                loading = 10;
            } else {
                category = "Obese";
                loading = 20;
            }

       
            double basePremium = getBasePremium(a.age, a.term);

            double smokerLoading = a.smoker ? 20 : 0;
            double totalLoading = loading + smokerLoading;

            double finalPremium =
                basePremium * (1 + totalLoading / 100.0);

            System.out.println("\nApplicant: " + a.name);
            System.out.println("Age: " + a.age);
            System.out.printf("BMI: %.2f%n", bmi);
            System.out.println("BMI Category: " + category);
            System.out.println("Base Premium: " + basePremium);
            System.out.println("Total Loading: " + totalLoading + "%");
            System.out.printf("Final Premium: %.2f%n", finalPremium);
        }

        System.out.println("\nBatch processing completed.");
    }
}


