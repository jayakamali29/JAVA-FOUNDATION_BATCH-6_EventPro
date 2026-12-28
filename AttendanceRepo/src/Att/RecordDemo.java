package Att;

public class RecordDemo {

    public static void main(String[] args) {

        AttendanceRecord record = new AttendanceRecord(
                "L101", "Asha", "2024-03-01", "P");

        System.out.println("Learner ID: " + record.learnerId());
        System.out.println("Name: " + record.learnerName());
        System.out.println("Date: " + record.date());
        System.out.println("Status: " + record.status());

        // record.learnerName = "Ravi"; // Compilation error
    }
}
