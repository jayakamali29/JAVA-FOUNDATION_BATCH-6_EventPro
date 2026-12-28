package attendance;

import java.util.*;
import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {

        // 1. HashMap using Learner and Course
        Map<Learner, Course> attendanceMap = new HashMap<>();

        Learner l1 = new Learner("L101", "Asha");
        Learner l2 = new Learner("L102", "Ravi");

        Course c1 = new Course("C101", "Java");

        attendanceMap.put(l1, c1);
        attendanceMap.put(l2, c1);

        System.out.println("HASHMAP REPORT");
        System.out.println("Total Learners: " + attendanceMap.size());

        // Check duplicate key
        Learner duplicate = new Learner("L101", "Asha");
        System.out.println("Same Learner: " +
                attendanceMap.containsKey(duplicate));


        // 2. String API attendance report
        String heading = "ATTENDANCE REPORT";

        System.out.println("\n" + heading);
        System.out.println("=".repeat(45));

        System.out.printf("%-10s %-12s %-12s %s%n",
                "ID", "NAME", "STATUS", "PERCENTAGE");

        String[] names = {"Asha", "Ravi", "Priya"};
        int[] present = {9, 7, 10};
        int total = 10;

        for (int i = 0; i < names.length; i++) {

            double percentage = (present[i] * 100.0) / total;

            System.out.printf("%-10s %-12s %-12s %.2f%%%n",
                    "L10" + (i + 1),
                    names[i].strip(),
                    present[i] + "/" + total,
                    percentage);
        }

        String message = "   Training Department   ";

        System.out.println("\nStrip: " + message.strip());
        System.out.println("Substring: " + heading.substring(0, 10));

        String joined = String.join(", ", names);
        System.out.println("Learners: " + joined);


        // 3. Parse and validate input
        System.out.println("\nINPUT VALIDATION");

        String[] lines = {
                "L101|Asha|2024-03-01|P",
                "L102|Ravi|2024-03-02|A",
                "L103|Priya|2024-03-03|P",
                "L104|Kumar",
                "L105|Meena|invalid-date|P",
                "L106|Arun|2024-03-04|X"
        };

        for (String line : lines) {

            String[] parts = line.split("\\|", -1);

            try {

                if (parts.length != 4)
                    throw new IllegalArgumentException("Incorrect fields");

                String id = parts[0].strip();
                String name = parts[1].strip();
                LocalDate date = LocalDate.parse(parts[2].strip());
                String status = parts[3].strip();

                if (id.isEmpty() || name.isEmpty())
                    throw new IllegalArgumentException("Empty field");

                if (!status.equals("P") && !status.equals("A"))
                    throw new IllegalArgumentException("Invalid status");

                System.out.println("Valid: " + id + " - " + name);

                // 4. Immutable record
                AttendanceRecord record =
                        new AttendanceRecord(id, name, date, status.charAt(0));

                System.out.println(record);

            } catch (Exception e) {

                System.out.println("Malformed: " + line
                        + " - " + e.getMessage());
            }
        }


        // 5. String, StringBuilder and StringBuffer
        System.out.println("\nSTRING COMPARISON");

        String str = "Java";
        str.concat(" Training");
        System.out.println("String: " + str);

        StringBuilder sb = new StringBuilder("Java");
        sb.append(" Training");
        System.out.println("StringBuilder: " + sb);

        StringBuffer buffer = new StringBuffer("Java");
        buffer.append(" Training");
        System.out.println("StringBuffer: " + buffer);
    }
}