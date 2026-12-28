package rental;

public class RentalPrinter {

    public void printDetails(Rental rental) {

        System.out.println("Customer: "
                + rental.getCustomer().getName());

        System.out.println("Vehicle: "
                + rental.getVehicle().getType());

        System.out.println("Registration: "
                + rental.getVehicle().getRegistrationNumber());
    }
}