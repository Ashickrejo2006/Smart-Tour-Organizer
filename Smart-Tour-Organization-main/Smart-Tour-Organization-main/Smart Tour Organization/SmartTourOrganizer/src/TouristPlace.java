public class TouristPlace {
    private final String name, description;
    public TouristPlace(String name, String description) { this.name=name; this.description=description; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    @Override public String toString() { return "- " + name + ": " + description; }
}
