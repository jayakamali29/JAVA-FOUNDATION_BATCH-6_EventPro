package rental;

public class Billing {

    public void generateBill(Rental rental) {
        System.out.println("Rental Amount: Rs."
                + rental.calculateAmount());
    }
}