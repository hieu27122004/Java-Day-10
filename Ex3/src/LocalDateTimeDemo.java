import java.time.*;

public class LocalDateTimeDemo {
    public static void main(String[] args) {
        LocalDateTime meeting = LocalDateTime.of(2024, 11, 11, 14, 0);
        System.out.println("Meeting: " + meeting);

        LocalDateTime now = LocalDateTime.now();
        System.out.println("Now: " + now);

        boolean hasConflict = checkConflict(
                now, now.plusHours(2),
                meeting, meeting.plusHours(1)
        );
        System.out.println("Conflict with meeting? " + hasConflict);
    }

    public static boolean checkConflict(LocalDateTime s1, LocalDateTime e1, LocalDateTime s2, LocalDateTime e2) {
        return s1.isBefore(e2) && s2.isBefore(e1);
    }
}
