import java.time.LocalTime;

public class Main {
    public static void main(String[] args) {
        System.out.println("Study Room Scheduler");

        Booking booking = new Booking(
                "Group B",
                LocalTime.of(9, 10),
                LocalTime.of(9, 30)
        );

        System.out.println(booking);
    }
}