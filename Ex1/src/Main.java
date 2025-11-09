import java.time.LocalDateTime;
import java.time.LocalDate;
import java.time.Period;
import java.util.List;
import java.util.Set;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        MeetingScheduler.scheduleMeeting(
                LocalDateTime.of(2024, 11, 11, 10, 0),
                "Asia/Ho_Chi_Minh",
                Arrays.asList("Asia/Ho_Chi_Minh", "Asia/Tokyo", "Europe/London", "America/New_York")
        );

        List<PayrollCalculator.PayrollPeriod> periods = PayrollCalculator.generatePayrollPeriods(
                LocalDate.of(2024, 1, 1),
                LocalDate.of(2024, 4, 1),
                Period.ofMonths(1)
        );
        periods.forEach(System.out::println);

        List<LocalDateTime> mondays = RecurringEventSystem.recurringEveryMonday(LocalDateTime.now(), 5);
        mondays.forEach(System.out::println);

        Set<LocalDate> holidays = Set.of(
                LocalDate.of(2024, 4, 30),
                LocalDate.of(2024, 5, 1)
        );
        BusinessCalendar cal = new BusinessCalendar(holidays);
        System.out.println("Làm việc 30/4? " + cal.isBusinessDay(LocalDate.of(2024, 4, 30)));
    }
}
