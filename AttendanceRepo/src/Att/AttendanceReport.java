package Att;

public class AttendanceReport {

    public static void main(String[] args) {

        String line = "=".repeat(50);

        String title = "ATTENDANCE REPORT";

        System.out.println(line);
        System.out.println(String.format("%25s", title));
        System.out.println(line);

        System.out.println(String.format("%-10s %-12s %-12s %-10s",
                "ID", "NAME", "PRESENT", "PERCENT"));

        String[] names = {"Asha", "Ravi", "Priya"};
        String[] ids = {"L101", "L102", "L103"};

        int[] present = {18, 15, 20};
        int total = 20;

        for (int i = 0; i < names.length; i++) {

            String name = names[i].strip();

            String shortName = name.substring(0, 3);

            double percentage = (present[i] * 100.0) / total;

            String result = String.format("%d/%d", present[i], total);

            System.out.println(String.format("%-10s %-12s %-12s %.0f%%",
                    ids[i], names[i], result, percentage));
        }

        System.out.println(line);

        String methods = String.join(", ",
                "format()", "repeat()", "strip()", "substring()", "join()");

        System.out.println("String methods used: " + methods);
    }
}