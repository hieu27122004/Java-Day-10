import java.time.*;
import java.util.*;

public class BusinessCalendar {
    private final Set<LocalDate> holidays;

    public BusinessCalendar(Collection<LocalDate> holidays) {
        this.holidays = new HashSet<>(holidays);
    }

    // Kiểm tra ngày làm việc hợp lệ (trừ cuối tuần và ngày nghỉ lễ)
    public boolean isBusinessDay(LocalDate date) {
        DayOfWeek day = date.getDayOfWeek();
        return day != DayOfWeek.SATURDAY &&
                day != DayOfWeek.SUNDAY &&
                !holidays.contains(date);
    }

    // Tính ngày làm việc tiếp theo
    public LocalDate nextBusinessDay(LocalDate date) {
        LocalDate d = date.plusDays(1);
        while (!isBusinessDay(d)) {
            d = d.plusDays(1);
        }
        return d;
    }

    // Đếm số ngày làm việc giữa 2 mốc thời gian
    public long countBusinessDays(LocalDate start, LocalDate end) {
        long count = 0;
        LocalDate d = start;
        while (!d.isAfter(end)) {
            if (isBusinessDay(d)) count++;
            d = d.plusDays(1);
        }
        return count;
    }
}
