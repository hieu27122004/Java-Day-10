import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class LocalDateDemo {
    public static void main(String[] args) {
        LocalDate today = LocalDate.now();
        LocalDate birthday = LocalDate.of(2000, 5, 21);

        System.out.println("Today: " + today);
        System.out.println("Birthday: " + birthday);
        System.out.println("Is leap year? " + birthday.isLeapYear());

        LocalDate nextWeek = today.plusWeeks(1);
        System.out.println("Next week: " + nextWeek);

        System.out.println("Day of week: " + today.getDayOfWeek());
        System.out.println("Days until birthday: " + ChronoUnit.DAYS.between(today, birthday.withYear(today.getYear())));

        // Định dạng ngày
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        System.out.println("Formatted: " + today.format(fmt));
    }
}
