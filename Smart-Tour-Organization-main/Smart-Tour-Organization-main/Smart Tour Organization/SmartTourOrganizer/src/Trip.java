public class Trip {
    private final String organizer, start, destination, season, transport;
    private final int travellers, days;
    private final double estimatedCost, budget;
    public Trip(String organizer, String start, String destination, String season, String transport,
                int travellers, int days, double estimatedCost, double budget) {
        this.organizer=organizer; this.start=start; this.destination=destination; this.season=season;
        this.transport=transport; this.travellers=travellers; this.days=days;
        this.estimatedCost=estimatedCost; this.budget=budget;
    }
    public String summary() {
        return "========== TRIP SUMMARY ==========\n" +
            "Organizer: " + organizer + "\nTravellers: " + travellers + "\nSeason: " + season +
            "\nDuration: " + days + " days\nStarting Location: " + start + "\nDestination: " + destination +
            "\nTransport: " + transport + "\nTravel Route: " + start + " -> " + destination +
            "\nTotal Estimated Cost: Rs." + String.format("%.2f", estimatedCost) +
            "\nYour Budget: Rs." + String.format("%.2f", budget) +
            "\nBudget Status: " + (estimatedCost <= budget ? "Within Budget" : "Budget Exceeded") +
            (estimatedCost > budget ? "\nExtra Amount Required: Rs." + String.format("%.2f", estimatedCost-budget) : "") + "\n==================================\n";
    }
}
