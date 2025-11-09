import java.time.*;
import java.time.format.DateTimeFormatter;

public class ZonedDateTimeDemo {
    public static void main(String[] args) {
        LocalDateTime meeting = LocalDateTime.of(2024, 11, 11, 10, 0);
        ZonedDateTime hcm = meeting.atZone(ZoneId.of("Asia/Ho_Chi_Minh"));
        ZonedDateTime tokyo = hcm.withZoneSameInstant(ZoneId.of("Asia/Tokyo"));
        ZonedDateTime london = hcm.withZoneSameInstant(ZoneId.of("Europe/London"));
        ZonedDateTime newYork = hcm.withZoneSameInstant(ZoneId.of("America/New_York"));

        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss z");
        System.out.println("Asia/Ho_Chi_Minh: " + hcm.format(fmt));
        System.out.println("Asia/Tokyo: " + tokyo.format(fmt));
        System.out.println("Europe/London: " + london.format(fmt));
        System.out.println("America/New_York: " + newYork.format(fmt));
    }
}
