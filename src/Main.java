import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalTime;

public class Main {
    public static void main(String[] args) {
        System.out.println("Study Room Scheduler");

        BufferedReader reader = Files.newBufferedReader(Path.of("bookings.csv"));
        reader.readLine(); // Skip the CSV header.
        String bookingRow = reader.readLine();

        if (bookingRow != null) {
            System.out.println(bookingRow);
        }
    }
}