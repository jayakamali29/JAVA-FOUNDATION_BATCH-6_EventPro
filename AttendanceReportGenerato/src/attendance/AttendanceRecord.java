package attendance;

import java.time.LocalDate;

public record AttendanceRecord(
        String learnerId,
        String learnerName,
        LocalDate date,
        char status) {
}