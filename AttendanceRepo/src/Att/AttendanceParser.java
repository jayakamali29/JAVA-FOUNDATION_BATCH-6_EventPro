package Att;

public class AttendanceParser {

    public static void main(String[] args) {

        String[] records = {
            "L101|Asha|2024-03-01|P",
            "L102|Ravi|2024-03-02|A",
            "L103|Priya|2024-03-03|P",
            "L104|John|2024-03-04",
            "L105|Kumar|2024-03-05|X",
            "L106||2024-03-06|P"
        };

        for (String record : records) {

            String[] data = record.split("\\|", -1);

            if (data.length != 4) {
                System.out.println("Malformed record: " + record);
                continue;
            }

            String id = data[0].strip();
            String name = data[1].strip();
            String date = data[2].strip();
            String status = data[3].strip();

            if (id.isEmpty() || name.isEmpty()
                    || !date.matches("\\d{4}-\\d{2}-\\d{2}")
                    || !(status.equals("P") || status.equals("A"))) {

                System.out.println("Malformed record: " + record);
            } else {
                System.out.println("Learner ID: " + id);
                System.out.println("Name: " + name);
                System.out.println("Date: " + date);
                System.out.println("Status: " + status);
                System.out.println("--------------------");
            }
        }
    }
}