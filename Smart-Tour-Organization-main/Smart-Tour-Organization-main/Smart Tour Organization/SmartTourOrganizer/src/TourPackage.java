public class TourPackage {
    private final String name, details;
    private final double pricePerPerson;
    public TourPackage(String name, String details, double pricePerPerson) {
        this.name=name; this.details=details; this.pricePerPerson=pricePerPerson;
    }
    public String getName() { return name; }
    public String getDetails() { return details; }
    public double getPricePerPerson() { return pricePerPerson; }
}
