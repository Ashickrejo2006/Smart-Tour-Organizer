import java.util.List;

public class Trip {

    private String organizerName;
    private int travellers;
    private String season;
    private int days;

    private String startLocation;
    private String destination;
    private String transport;

    private double budget;
    private double estimatedCost;

    private List<String> route;

    public Trip(
            String organizerName,
            int travellers,
            String season,
            int days,
            String startLocation,
            String destination,
            String transport,
            double budget,
            double estimatedCost,
            List<String> route) {

        this.organizerName = organizerName;
        this.travellers = travellers;
        this.season = season;
        this.days = days;
        this.startLocation = startLocation;
        this.destination = destination;
        this.transport = transport;
        this.budget = budget;
        this.estimatedCost = estimatedCost;
        this.route = route;
    }

    public String getOrganizerName() {
        return organizerName;
    }

    public int getTravellers() {
        return travellers;
    }

    public String getSeason() {
        return season;
    }

    public int getDays() {
        return days;
    }

    public String getStartLocation() {
        return startLocation;
    }

    public String getDestination() {
        return destination;
    }

    public String getTransport() {
        return transport;
    }

    public double getBudget() {
        return budget;
    }

    public double getEstimatedCost() {
        return estimatedCost;
    }

    public List<String> getRoute() {
        return route;
    }
}