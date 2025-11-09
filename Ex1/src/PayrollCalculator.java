import java.time.*;
import java.util.*;

public class PayrollCalculator {
    // Tính danh sách các kỳ lương giữa 2 mốc thời gian
    public static List<PayrollPeriod> generatePayrollPeriods(LocalDate start, LocalDate end, Period period) {
        List<PayrollPeriod> payrolls = new ArrayList<>();
        LocalDate cursor = start;
        while (!cursor.isAfter(end)) {
            LocalDate periodEnd = cursor.plus(period).minusDays(1);
            if (periodEnd.isAfter(end)) periodEnd = end;
            payrolls.add(new PayrollPeriod(cursor, periodEnd));
            cursor = periodEnd.plusDays(1);
        }
        return payrolls;
    }

    // Lớp mô tả một kỳ lương
    public static class PayrollPeriod {
        public LocalDate from;
        public LocalDate to;
        public PayrollPeriod(LocalDate from, LocalDate to) {
            this.from = from;
            this.to = to;
        }
        @Override
        public String toString() {
            return from + " -> " + to;
        }
    }
}
