import java.time.*;

public class LocalTimeDemo {
    public static void main(String[] args) {
        LocalTime now = LocalTime.now();
        LocalTime start = LocalTime.of(8, 0);
        LocalTime end = LocalTime.of(17, 30);

        System.out.println("Current time: " + now);
        System.out.println("Is within business hours? " + (now.isAfter(start) && now.isBefore(end)));
        System.out.println("Add 2h 15m: " + now.plusHours(2).plusMinutes(15));
    }
}
