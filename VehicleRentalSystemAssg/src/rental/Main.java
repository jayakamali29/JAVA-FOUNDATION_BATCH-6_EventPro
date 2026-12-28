package rental;

public class Main {

    public static void main(String[] args) {

        Customer customer = new Customer("Arun", "C101");

        Vehicle car = new Car("TN01AB1234");

        Rental rental = new Rental(car, customer, 5, 2);

        RentalPrinter printer = new RentalPrinter();
        Billing billing = new Billing();

        printer.printDetails(rental);
        billing.generateBill(rental);

        System.out.println("Insurance: Rs."
                + ((Insurable) car).calculateInsurance());
    }
}