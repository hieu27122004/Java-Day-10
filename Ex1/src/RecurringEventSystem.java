import java.time.*;
import java.time.temporal.*;
import java.util.*;

public class RecurringEventSystem {
    // Tính ngày lặp lại dựa trên TemporalAdjuster hoặc loại lặp lại
    public static List<LocalDateTime> calculateRecurringEvents(
            LocalDateTime start, TemporalAdjuster adjuster, int occurrences) {
        List<LocalDateTime> result = new ArrayList<>();
        LocalDateTime current = start;
        for (int i = 0; i < occurrences; i++) {
            result.add(current);
            current = current.with(adjuster);
        }
        return result;
    }

    // Ví dụ tạo lặp lại mỗi thứ 2 hằng tuần
    public static List<LocalDateTime> recurringEveryMonday(LocalDateTime start, int count) {
        List<LocalDateTime> result = new ArrayList<>();
        LocalDateTime current = start.with(TemporalAdjusters.nextOrSame(DayOfWeek.MONDAY));
        for (int i = 0; i < count; i++) {
            result.add(current);
            current = current.plusWeeks(1);
        }
        return result;
    }
}
