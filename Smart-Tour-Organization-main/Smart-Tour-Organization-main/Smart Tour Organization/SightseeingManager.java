import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class SightseeingManager {

    private Map<String, List<TouristPlace>> destinationPlaces;

    public SightseeingManager() {

        destinationPlaces = new LinkedHashMap<>();

        // 1. OOTY
        addPlaces("Ooty",
                new TouristPlace("Botanical Garden", 50),
                new TouristPlace("Doddabetta Peak", 20),
                new TouristPlace("Ooty Lake", 30),
                new TouristPlace("Rose Garden", 50),
                new TouristPlace("Pykara Lake", 50));

        // 2. KODAIKANAL
        addPlaces("Kodaikanal",
                new TouristPlace("Coaker's Walk", 30),
                new TouristPlace("Bryant Park", 30),
                new TouristPlace("Kodai Lake", 50),
                new TouristPlace("Pillar Rocks", 20),
                new TouristPlace("Pine Forest", 0));

        // 3. MUNNAR
        addPlaces("Munnar",
                new TouristPlace("Tea Museum", 150),
                new TouristPlace("Mattupetty Dam", 50),
                new TouristPlace("Echo Point", 30),
                new TouristPlace("Top Station", 20),
                new TouristPlace("Eravikulam National Park", 200));

        // 4. MANALI
        addPlaces("Manali",
                new TouristPlace("Hadimba Temple", 0),
                new TouristPlace("Solang Valley", 50),
                new TouristPlace("Old Manali", 0),
                new TouristPlace("Vashisht Temple", 0),
                new TouristPlace("Manu Temple", 0));

        // 5. COORG
        addPlaces("Coorg",
                new TouristPlace("Abbey Falls", 20),
                new TouristPlace("Raja's Seat", 20),
                new TouristPlace("Dubare Elephant Camp", 100),
                new TouristPlace("Talacauvery", 0),
                new TouristPlace("Namdroling Monastery", 0));

        // 6. WAYANAD
        addPlaces("Wayanad",
                new TouristPlace("Edakkal Caves", 50),
                new TouristPlace("Banasura Sagar Dam", 40),
                new TouristPlace("Pookode Lake", 40),
                new TouristPlace("Soochipara Falls", 50),
                new TouristPlace("Lakkidi View Point", 0));

        // 7. JAIPUR
        addPlaces("Jaipur",
                new TouristPlace("Amber Fort", 100),
                new TouristPlace("Hawa Mahal", 50),
                new TouristPlace("City Palace", 200),
                new TouristPlace("Jantar Mantar", 50),
                new TouristPlace("Nahargarh Fort", 50));

        // 8. MYSORE
        addPlaces("Mysore",
                new TouristPlace("Mysore Palace", 100),
                new TouristPlace("Chamundi Hills", 0),
                new TouristPlace("Brindavan Gardens", 30),
                new TouristPlace("St. Philomena's Church", 0),
                new TouristPlace("Mysore Zoo", 100));
    }

    // Add attractions to a destination
    private void addPlaces(
            String destination,
            TouristPlace... places) {

        destinationPlaces.put(
                destination.toLowerCase(),
                new ArrayList<>(Arrays.asList(places))
        );
    }

    // Get attractions using destination name
    private List<TouristPlace> getPlaces(String destination) {

        if (destination == null) {
            return null;
        }

        return destinationPlaces.get(
                destination.trim().toLowerCase()
        );
    }

    // Display tourist attractions
    public void displayAttractions(String destination) {

        List<TouristPlace> places = getPlaces(destination);

        if (places == null) {
            System.out.println("Destination not found.");
            return;
        }

        System.out.println("\n========== "
                + destination.toUpperCase()
                + " TOURIST ATTRACTIONS ==========");

        for (int i = 0; i < places.size(); i++) {

            TouristPlace place = places.get(i);

            System.out.println(
                    (i + 1) + ". "
                    + place.getPlaceName()
                    + " - Rs." + place.getEntryFee()
                    + " per person"
            );
        }
    }

    // Display available tour packages
    public void displayPackages(
            String destination,
            int travellers,
            int days,
            double budget) {

        List<TouristPlace> places = getPlaces(destination);

        if (places == null) {
            System.out.println("Destination not found.");
            return;
        }

        if (travellers <= 0 || days <= 0 || budget <= 0) {
            System.out.println("Please enter valid positive values.");
            return;
        }

        System.out.println("\n========== "
                + destination.toUpperCase()
                + " TOUR PACKAGES ==========");

        System.out.println("Travellers: " + travellers);
        System.out.println("Duration: " + days + " days");
        System.out.println("Total Budget: Rs." + budget);

        TourPackage economy =
                createPackage(
                        "ECONOMY PACKAGE",
                        places,
                        3,
                        travellers,
                        days
                );

        TourPackage standard =
                createPackage(
                        "STANDARD PACKAGE",
                        places,
                        4,
                        travellers,
                        days
                );

        TourPackage premium =
                createPackage(
                        "PREMIUM PACKAGE",
                        places,
                        5,
                        travellers,
                        days
                );

        List<TourPackage> packages =
                Arrays.asList(economy, standard, premium);

        // Display all packages
        for (int i = 0; i < packages.size(); i++) {

            TourPackage current = packages.get(i);

            System.out.println("\n"
                    + (i + 1) + ". "
                    + current.getPackageName());

            for (TouristPlace place : current.getPlaces()) {

                System.out.println(
                        "   - " + place.getPlaceName()
                );
            }

            System.out.println(
                    "Total Estimated Cost: Rs."
                    + current.getTotalCost()
            );

            System.out.println(
                    "Cost Per Person: Rs."
                    + (current.getTotalCost() / travellers)
            );

            if (current.getTotalCost() <= budget) {

                System.out.println("Status: Within Budget");

            } else {

                System.out.println("Status: Exceeds Budget");
            }
        }

        // Smart package recommendation
        TourPackage recommended = null;

        for (TourPackage current : packages) {

            if (current.getTotalCost() <= budget) {
                recommended = current;
            }
        }

        System.out.println(
                "\n========== SMART RECOMMENDATION =========="
        );

        if (recommended != null) {

            System.out.println(
                    "Recommended: "
                    + recommended.getPackageName()
            );

            System.out.println(
                    "Total Cost: Rs."
                    + recommended.getTotalCost()
            );

            System.out.println(
                    "Per Person: Rs."
                    + (recommended.getTotalCost() / travellers)
            );

        } else {

            System.out.println(
                    "No package fits your budget."
            );

            System.out.println(
                    "Please increase your budget."
            );
        }
    }

    // Calculate package cost
    private TourPackage createPackage(
            String name,
            List<TouristPlace> allPlaces,
            int numberOfPlaces,
            int travellers,
            int days) {

        List<TouristPlace> selectedPlaces =
                new ArrayList<>();

        double entryCost = 0;

        for (int i = 0; i < numberOfPlaces; i++) {

            TouristPlace place = allPlaces.get(i);

            selectedPlaces.add(place);

            entryCost +=
                    place.getEntryFee() * travellers;
        }

        // Sample local transport cost
        double localTransportCost = 1500 * days;

        double totalCost =
                entryCost + localTransportCost;

        return new TourPackage(
                name,
                selectedPlaces,
                totalCost
        );
    }
}