import java.time.*;
import java.time.temporal.ChronoUnit;

public class PeriodDurationDemo {
    public static void main(String[] args) {
        // Tính tuổi, thời gian làm việc
        LocalDate birth = LocalDate.of(2000, 2, 29);
        LocalDate now = LocalDate.now();
        Period age = Period.between(birth, now);

        System.out.printf("You are %d years, %d months, %d days old%n", age.getYears(), age.getMonths(), age.getDays());

        LocalTime start = LocalTime.of(9, 0);
        LocalTime end = LocalTime.of(17, 0);
        Duration workDuration = Duration.between(start, end);

        System.out.printf("Working hours: %d hours %d minutes%n", workDuration.toHours(), workDuration.toMinutesPart());

        // Milestone dự án
        LocalDate projectStart = LocalDate.of(2024, 1, 1);
        Period development = Period.ofMonths(6);
        LocalDate devEnd = projectStart.plus(development);
        System.out.println("Development ends: " + devEnd);
    }
}
