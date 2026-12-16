import java.util.List;

public class TourPackage {

    private String packageName;
    private List<TouristPlace> places;
    private double totalCost;

    public TourPackage(
            String packageName,
            List<TouristPlace> places,
            double totalCost) {

        this.packageName = packageName;
        this.places = places;
        this.totalCost = totalCost;
    }

    public String getPackageName() {
        return packageName;
    }

    public List<TouristPlace> getPlaces() {
        return places;
    }

    public double getTotalCost() {
        return totalCost;
    }

    public void displayPackage() {

        System.out.println("\nPackage: " + packageName);

        System.out.println("Tourist Places:");

        for (TouristPlace place : places) {
            System.out.println("- " + place.getPlaceName());
        }

        System.out.println("Total Estimated Cost: Rs." + totalCost);
    }
}