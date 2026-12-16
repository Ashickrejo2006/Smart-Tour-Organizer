public class Destination {

    private String name;
    private String state;
    private String bestSeason;

    private double hotelCost;
    private double foodCost;
    private double sightseeingCost;

    public Destination(String name, String state,
                       String bestSeason,
                       double hotelCost,
                       double foodCost,
                       double sightseeingCost) {

        this.name = name;
        this.state = state;
        this.bestSeason = bestSeason;
        this.hotelCost = hotelCost;
        this.foodCost = foodCost;
        this.sightseeingCost = sightseeingCost;
    }

    public String getName() {
        return name;
    }

    public String getState() {
        return state;
    }

    public String getBestSeason() {
        return bestSeason;
    }

    public double getHotelCost() {
        return hotelCost;
    }

    public double getFoodCost() {
        return foodCost;
    }

    public double getSightseeingCost() {
        return sightseeingCost;
    }

    public boolean isSuitableForSeason(String season) {

        String[] seasons = bestSeason.split(",");

        for (String s : seasons) {

            if (s.trim().equalsIgnoreCase(season.trim())) {
                return true;
            }
        }

        return false;
    }

    public void displayDetails() {

        System.out.println("\nDestination: " + name);
        System.out.println("State: " + state);
        System.out.println("Best Season: " + bestSeason);
        System.out.println("Hotel Cost Per Person/Day: Rs." + hotelCost);
        System.out.println("Food Cost Per Person/Day: Rs." + foodCost);
        System.out.println("Sightseeing Estimate Per Person: Rs." + sightseeingCost);
    }
}