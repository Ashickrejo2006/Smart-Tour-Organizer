public class TouristPlace {

    private String placeName;
    private double entryFee;

    public TouristPlace(String placeName, double entryFee) {
        this.placeName = placeName;
        this.entryFee = entryFee;
    }

    public String getPlaceName() {
        return placeName;
    }

    public double getEntryFee() {
        return entryFee;
    }
}