public class Destination {
    private final String name, state, bestSeason, type;
    private final double hotelPerPersonPerDay, foodPerPersonPerDay, sightseeingPerPerson;

    public Destination(String name, String state, String bestSeason, String type,
                       double hotelPerPersonPerDay, double foodPerPersonPerDay, double sightseeingPerPerson) {
        this.name = name; this.state = state; this.bestSeason = bestSeason; this.type = type;
        this.hotelPerPersonPerDay = hotelPerPersonPerDay;
        this.foodPerPersonPerDay = foodPerPersonPerDay;
        this.sightseeingPerPerson = sightseeingPerPerson;
    }
    public String getName() { return name; }
    public String getState() { return state; }
    public String getBestSeason() { return bestSeason; }
    public String getType() { return type; }
    public double getHotelPerPersonPerDay() { return hotelPerPersonPerDay; }
    public double getFoodPerPersonPerDay() { return foodPerPersonPerDay; }
    public double getSightseeingPerPerson() { return sightseeingPerPerson; }
    public boolean isSuitableForSeason(String season) {
        return bestSeason.equalsIgnoreCase("All seasons") || bestSeason.equalsIgnoreCase(season) || bestSeason.equalsIgnoreCase("Winter/Summer");
    }
    @Override public String toString() {
        return name + " - " + state + " | Type: " + type + " | Best season: " + bestSeason;
    }
}
