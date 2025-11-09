import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class MeetingScheduler {
    // Tạo lịch họp cho nhiều múi giờ khác nhau
    public static void scheduleMeeting(LocalDateTime localTime, String baseZone, List<String> participantZones) {
        ZonedDateTime baseZoned = localTime.atZone(ZoneId.of(baseZone));
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss z");
        System.out.println("=== Thời gian họp cho các khu vực ===");
        for (String zone : participantZones) {
            ZonedDateTime zonedTime = baseZoned.withZoneSameInstant(ZoneId.of(zone));
            System.out.println(zone + ": " + zonedTime.format(fmt));
        }
    }
}
