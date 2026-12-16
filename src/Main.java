import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalTime;
import java.time.Duration;
import java.util.Comparator;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException {
        System.out.println("Study Room Scheduler");

        List<Booking> bookings = new ArrayList<>();

        BufferedReader reader = Files.newBufferedReader(Path.of("bookings.csv"));
        reader.readLine(); // Skip the CSV header.

        String bookingRow;
        while ((bookingRow = reader.readLine()) != null) {
            String[] fields = bookingRow.split(",");
            String groupName = fields[0];
            LocalTime startTime = LocalTime.parse(fields[1]);
            LocalTime endTime = LocalTime.parse(fields[2]);

            bookings.add(new Booking(groupName, startTime, endTime));
        }

        // Earliest finish goes first so the scheduler can leave more time for later bookings.
        bookings.sort(Comparator.comparing(Booking::getEndTime));

        List<Booking> acceptedBookings = new ArrayList<>();
        Booking lastAccepted = null;

        for (Booking candidate : bookings) {
            // Take the earliest request that leaves enough time after the last booking.
            if (lastAccepted == null || canFollow(lastAccepted, candidate)) {
                acceptedBookings.add(candidate);
                lastAccepted = candidate;
            }
        }

        System.out.println("\nAccepted Bookings");

        for (Booking booking : acceptedBookings) {
            System.out.println(booking);
        }
    }

    private static boolean canFollow(Booking lastAccepted, Booking candidate) {
        // Measure the gap from the accepted booking's end to the candidate's start.
        long gapMinutes = Duration.between(
                lastAccepted.getEndTime(),
                candidate.getStartTime()
        ).toMinutes();

        return gapMinutes >= 10;
    }
}