import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class FileManager {

    public void saveTrip(Trip trip) {

        try (FileWriter writer =
                new FileWriter("TripReport.txt", true)) {

            writer.write("\n====================================\n");

            writer.write("SMART TOUR ORGANIZER REPORT\n");

            writer.write("Date: " + LocalDateTime.now() + "\n");

            writer.write("====================================\n");

            writer.write(
                "Organizer: " + trip.getOrganizerName() + "\n"
            );

            writer.write(
                "Travellers: " + trip.getTravellers() + "\n"
            );

            writer.write(
                "Season: " + trip.getSeason() + "\n"
            );

            writer.write(
                "Duration: " + trip.getDays() + " days\n"
            );

            writer.write(
                "Starting Location: " + trip.getStartLocation() + "\n"
            );

            writer.write(
                "Destination: " + trip.getDestination() + "\n"
            );

            writer.write(
                "Transport: " + trip.getTransport() + "\n"
            );

            writer.write(
                "Route: " + String.join(" -> ", trip.getRoute()) + "\n"
            );

            writer.write(
                "Budget: Rs." + trip.getBudget() + "\n"
            );

            writer.write(
                "Estimated Cost: Rs." + trip.getEstimatedCost() + "\n"
            );

            writer.write("====================================\n");

            System.out.println("\nTrip report saved successfully!");

        } catch (IOException e) {

            System.out.println("Error saving trip report: " + e.getMessage());
        }
    }
}