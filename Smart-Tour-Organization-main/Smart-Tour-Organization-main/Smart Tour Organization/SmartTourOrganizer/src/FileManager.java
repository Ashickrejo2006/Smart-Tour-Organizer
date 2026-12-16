import java.io.*;
import java.nio.file.*;
public class FileManager {
    public void saveTrip(Trip trip) {
        try {
            Files.write(Paths.get("TripReport.txt"), trip.summary().getBytes(), StandardOpenOption.CREATE, StandardOpenOption.APPEND);
            System.out.println("Trip report saved in TripReport.txt");
        } catch (IOException e) { System.out.println("Could not save report: " + e.getMessage()); }
    }
}
