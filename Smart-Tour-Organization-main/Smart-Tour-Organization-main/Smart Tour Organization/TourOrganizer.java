import java.util.*;

public class TourOrganizer {

    private Scanner scanner;
    private List<Destination> destinations;
    private Graph graph;
    private BFS bfs;
    private BudgetCalculator calculator;
    private FileManager fileManager;
    private SightseeingManager sightseeingManager;

    // Constructor
    public TourOrganizer() {

        scanner = new Scanner(System.in);
        destinations = new ArrayList<>();
        graph = new Graph();
        bfs = new BFS();
        calculator = new BudgetCalculator();
        fileManager = new FileManager();
        sightseeingManager = new SightseeingManager();

        loadDestinations();
        loadRoutes();
    }

    // Load all destinations
    private void loadDestinations() {

        destinations.add(new Destination(
                "Ooty", "Tamil Nadu", "Summer,Winter",
                1200, 400, 500));

        destinations.add(new Destination(
                "Kodaikanal", "Tamil Nadu", "Summer,Winter",
                1000, 350, 450));

        destinations.add(new Destination(
                "Munnar", "Kerala", "Winter,Monsoon",
                1300, 450, 600));

        destinations.add(new Destination(
                "Manali", "Himachal Pradesh", "Winter,Spring",
                1800, 600, 800));

        destinations.add(new Destination(
                "Coorg", "Karnataka", "Monsoon,Winter",
                1100, 400, 500));

        destinations.add(new Destination(
                "Wayanad", "Kerala", "Monsoon,Winter",
                1000, 350, 450));

        destinations.add(new Destination(
                "Jaipur", "Rajasthan", "Winter,Spring",
                1400, 500, 700));

        destinations.add(new Destination(
                "Mysore", "Karnataka", "Winter,Spring",
                1000, 400, 500));
    }

    // Load travel routes
    private void loadRoutes() {

        graph.addRoute("Chennai", "Ooty");
        graph.addRoute("Chennai", "Kodaikanal");
        graph.addRoute("Chennai", "Bengaluru");

        graph.addRoute("Ooty", "Munnar");
        graph.addRoute("Ooty", "Coorg");

        graph.addRoute("Kodaikanal", "Madurai");
        graph.addRoute("Madurai", "Munnar");

        graph.addRoute("Munnar", "Kochi");

        graph.addRoute("Coorg", "Mysore");
        graph.addRoute("Mysore", "Bengaluru");

        graph.addRoute("Kochi", "Wayanad");

        graph.addRoute("Bengaluru", "Manali");
        graph.addRoute("Bengaluru", "Jaipur");
    }

    // Main menu
    public void start() {

        int choice;

        do {

            System.out.println("\n======================================");
            System.out.println("          SMART TOUR ORGANIZER");
            System.out.println("======================================");

            System.out.println("1. Plan New Trip");
            System.out.println("2. Explore Destinations");
            System.out.println("3. Explore Tourist Attractions");
            System.out.println("4. View Tour Packages");
            System.out.println("5. Find Travel Routes");
            System.out.println("6. Display Available Routes");
            System.out.println("7. Exit");
            System.out.println("8. Smart Travel Consultant");

            System.out.println("--------------------------------------");

            choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    planTrip();
                    break;

                case 2:
                    exploreDestinations();
                    break;

                case 3:
                    exploreTouristAttractions();
                    break;

                case 4:
                    viewTourPackages();
                    break;

                case 5:
                    findTravelRoute();
                    break;

                case 6:
                    graph.displayGraph();
                    break;

                case 7:
                    System.out.println(
                            "\nThank you for using Smart Tour Organizer!");
                    break;

                case 8:
                    smartTravelConsultant();
                    break;

                default:
                    System.out.println("Invalid choice. Enter 1 to 8.");
            }

        } while (choice != 7);
    }

    // Explore destinations
    private void exploreDestinations() {

        System.out.println("\n========== AVAILABLE DESTINATIONS ==========");

        for (int i = 0; i < destinations.size(); i++) {

            System.out.println("\n" + (i + 1) + ".");

            destinations.get(i).displayDetails();
        }
    }

    // Find destination
    private Destination getDestination(String name) {

        for (Destination destination : destinations) {

            if (destination.getName().equalsIgnoreCase(name.trim())) {
                return destination;
            }
        }

        return null;
    }

    // SMART TRAVEL CONSULTANT
    private void smartTravelConsultant() {

        System.out.println("\n======================================");
        System.out.println("       SMART TRAVEL CONSULTANT");
        System.out.println("======================================");

        System.out.println("Welcome to our travel agency!");
        System.out.println("Let's find the perfect holiday for you.");

        // Customer requirements
        int travellers = readPositiveInt(
                "\nEnter number of travellers: ");

        double budget = readPositiveDouble(
                "Enter total group budget (Rs.): ");

        int days = readPositiveInt(
                "Enter trip duration in days: ");

        System.out.print("Enter starting location: ");

        String startLocation = scanner.nextLine().trim();

        while (startLocation.isEmpty()) {

            System.out.print("Starting location cannot be empty. Enter again: ");

            startLocation = scanner.nextLine().trim();
        }

        // Experience preference
        System.out.println("\n========== TRAVEL EXPERIENCE ==========");

        System.out.println("1. Hill Station");
        System.out.println("2. Nature and Waterfalls");
        System.out.println("3. Adventure and Activities");
        System.out.println("4. Historical and Cultural Places");
        System.out.println("5. Relaxing Holiday");
        System.out.println("6. Wildlife and Forest");
        System.out.println("7. Any Experience");

        int preference = readInt(
                "Select your preferred experience: ");

        if (preference < 1 || preference > 7) {

            System.out.println("Invalid preference.");

            return;
        }

        // Season
        System.out.println("\n========== TRAVEL SEASON ==========");

        System.out.println("1. Summer");
        System.out.println("2. Winter");
        System.out.println("3. Monsoon");
        System.out.println("4. Spring");

        int seasonChoice = readInt(
                "Select your travel season: ");

        String season;

        switch (seasonChoice) {

            case 1:
                season = "Summer";
                break;

            case 2:
                season = "Winter";
                break;

            case 3:
                season = "Monsoon";
                break;

            case 4:
                season = "Spring";
                break;

            default:
                System.out.println("Invalid season.");

                return;
        }

        // Transportation
        System.out.println("\n========== TRANSPORTATION ==========");

        System.out.println("1. Bus");
        System.out.println("2. Train");
        System.out.println("3. Car");
        System.out.println("4. Bike");

        int transportChoice = readInt(
                "Select transportation: ");

        String transport;

        switch (transportChoice) {

            case 1:
                transport = "Bus";
                break;

            case 2:
                transport = "Train";
                break;

            case 3:
                transport = "Car";
                break;

            case 4:
                transport = "Bike";
                break;

            default:
                System.out.println("Invalid transportation choice.");

                return;
        }

        // Generate recommendations
        List<DestinationRecommendation> recommendations =
                new ArrayList<>();

        for (Destination destination : destinations) {

            // Check season
            if (!destination.isSuitableForSeason(season)) {
                continue;
            }

            // Calculate total group cost
            double estimatedCost = calculator.calculateTotalCost(
                    destination,
                    travellers,
                    days,
                    transport
            );

            // Check preference
            boolean preferenceMatch =
                    matchesPreference(destination.getName(), preference);

            // Calculate recommendation score
            double score = calculateScore(
                    estimatedCost,
                    budget,
                    preferenceMatch,
                    preference
            );

            recommendations.add(
                    new DestinationRecommendation(
                            destination,
                            estimatedCost,
                            score,
                            preferenceMatch
                    )
            );
        }

        if (recommendations.isEmpty()) {

            System.out.println(
                    "\nSorry! No destinations match your selected season.");

            return;
        }

        // Sort recommendations
        recommendations.sort((a, b) -> {

            boolean aAffordable = a.estimatedCost <= budget;
            boolean bAffordable = b.estimatedCost <= budget;

            if (aAffordable != bAffordable) {
                return aAffordable ? -1 : 1;
            }

            int scoreComparison =
                    Double.compare(b.score, a.score);

            if (scoreComparison != 0) {
                return scoreComparison;
            }

            return Double.compare(
                    a.estimatedCost,
                    b.estimatedCost
            );
        });

        // Display recommendations
        System.out.println("\n======================================");
        System.out.println("       OUR DESTINATION SUGGESTIONS");
        System.out.println("======================================");

        System.out.println("Travellers: " + travellers);
        System.out.println("Total Group Budget: Rs." + budget);
        System.out.println("Budget Per Person: Rs."
                + (budget / travellers));
        System.out.println("Duration: " + days + " days");
        System.out.println("Starting Location: " + startLocation);
        System.out.println("Preferred Season: " + season);
        System.out.println("Transportation: " + transport);

        int resultCount = Math.min(3, recommendations.size());

        for (int i = 0; i < resultCount; i++) {

            DestinationRecommendation recommendation =
                    recommendations.get(i);

            Destination destination = recommendation.destination;

            System.out.println("\n--------------------------------------");

            System.out.println(
                    "RECOMMENDATION " + (i + 1));

            System.out.println("--------------------------------------");

            System.out.println(
                    "Destination: " + destination.getName());

            System.out.println(
                    "Estimated Group Cost: Rs."
                    + recommendation.estimatedCost);

            System.out.println(
                    "Cost Per Person: Rs."
                    + (recommendation.estimatedCost / travellers));

            System.out.println(
                    "Recommendation Score: "
                    + String.format("%.1f", recommendation.score)
                    + "/100");

            if (recommendation.estimatedCost <= budget) {

                System.out.println("Budget Status: Within Budget");

                System.out.println(
                        "Remaining Budget: Rs."
                        + (budget - recommendation.estimatedCost));

            } else {

                System.out.println("Budget Status: Exceeds Budget");

                System.out.println(
                        "Additional Budget Required: Rs."
                        + (recommendation.estimatedCost - budget));
            }

            if (recommendation.preferenceMatch) {

                System.out.println(
                        "Preference: Matches your interest");

            } else {

                System.out.println(
                        "Preference: Alternative destination");
            }

            List<String> route = bfs.findRoute(
                    graph,
                    startLocation,
                    destination.getName()
            );

            if (!route.isEmpty()) {

                System.out.println(
                        "Suggested Route: "
                        + String.join(" -> ", route));

            } else {

                System.out.println(
                        "Suggested Route: Not available in our sample route network");
            }

            System.out.println(
                    "Why this destination? "
                    + getRecommendationReason(
                            destination.getName(),
                            preference
                    ));
        }

        // Select a recommended destination
        System.out.println("\n======================================");

        System.out.println("Would you like to explore a destination?");

        System.out.println("1. Explore Recommendation 1");
        System.out.println("2. Explore Recommendation 2");
        System.out.println("3. Explore Recommendation 3");
        System.out.println("4. Return to Main Menu");

        int selection = readInt("Enter your choice: ");

        if (selection >= 1 && selection <= resultCount) {

            DestinationRecommendation selected =
                    recommendations.get(selection - 1);

            System.out.println(
                    "\nYou selected: "
                    + selected.destination.getName());

            sightseeingManager.displayAttractions(
                    selected.destination.getName()
            );

        } else if (selection != 4) {

            System.out.println("Invalid selection.");
        }
    }

    // Check whether destination matches customer preference
    private boolean matchesPreference(
            String destination,
            int preference) {

        String name = destination.toLowerCase(Locale.ROOT);

        switch (preference) {

            case 1:
                return name.equals("ooty")
                        || name.equals("kodaikanal")
                        || name.equals("munnar")
                        || name.equals("manali");

            case 2:
                return name.equals("ooty")
                        || name.equals("kodaikanal")
                        || name.equals("munnar")
                        || name.equals("coorg")
                        || name.equals("wayanad");

            case 3:
                return name.equals("manali")
                        || name.equals("coorg")
                        || name.equals("wayanad");

            case 4:
                return name.equals("jaipur")
                        || name.equals("mysore");

            case 5:
                return name.equals("ooty")
                        || name.equals("kodaikanal")
                        || name.equals("munnar")
                        || name.equals("coorg")
                        || name.equals("mysore");

            case 6:
                return name.equals("wayanad");

            case 7:
                return true;

            default:
                return false;
        }
    }

    // Recommendation score
    private double calculateScore(
            double estimatedCost,
            double budget,
            boolean preferenceMatch,
            int preference) {

        double preferenceScore;

        if (preference == 7) {

            preferenceScore = 70;

        } else {

            preferenceScore = preferenceMatch ? 70 : 20;
        }

        double affordabilityScore;

        if (estimatedCost <= budget) {

            affordabilityScore = 30;

        } else {

            double extraPercentage =
                    (estimatedCost - budget) / budget;

            affordabilityScore = Math.max(
                    0,
                    30 - (extraPercentage * 30)
            );
        }

        return preferenceScore + affordabilityScore;
    }

    // Explain destination recommendation
    private String getRecommendationReason(
            String destination,
            int preference) {

        if (matchesPreference(destination, preference)) {

            switch (preference) {

                case 1:
                    return "Suitable for hill station lovers.";

                case 2:
                    return "Offers natural attractions and scenic places.";

                case 3:
                    return "Suitable for adventure and outdoor activities.";

                case 4:
                    return "Offers historical and cultural experiences.";

                case 5:
                    return "Suitable for a relaxing holiday.";

                case 6:
                    return "Suitable for wildlife and forest experiences.";

                case 7:
                    return "Suggested based on your budget and season.";
            }
        }

        return "Suggested as an alternative based on your budget and season.";
    }

    // Recommendation data
    private static class DestinationRecommendation {

        Destination destination;
        double estimatedCost;
        double score;
        boolean preferenceMatch;

        DestinationRecommendation(
                Destination destination,
                double estimatedCost,
                double score,
                boolean preferenceMatch) {

            this.destination = destination;
            this.estimatedCost = estimatedCost;
            this.score = score;
            this.preferenceMatch = preferenceMatch;
        }
    }

    // Explore tourist attractions
    private void exploreTouristAttractions() {

        System.out.println("\n========== TOURIST ATTRACTIONS ==========");

        System.out.print("Enter destination name: ");

        String destination = scanner.nextLine().trim();

        if (getDestination(destination) == null) {

            System.out.println("Destination not found.");

            return;
        }

        sightseeingManager.displayAttractions(destination);
    }

    // View tour packages
    private void viewTourPackages() {

        System.out.println("\n========== TOUR PACKAGE PLANNER ==========");

        System.out.print("Enter destination name: ");

        String destination = scanner.nextLine().trim();

        if (getDestination(destination) == null) {

            System.out.println("Destination not found.");

            return;
        }

        int travellers = readPositiveInt(
                "Enter number of travellers: ");

        int days = readPositiveInt(
                "Enter number of days: ");

        double budget = readPositiveDouble(
                "Enter total sightseeing budget (Rs.): ");

        sightseeingManager.displayPackages(
                destination,
                travellers,
                days,
                budget
        );
    }

    // Plan a new trip
    private void planTrip() {

        System.out.println("\n========== PLAN NEW TRIP ==========");

        System.out.print("Enter organizer name: ");

        String organizerName = scanner.nextLine().trim();

        if (organizerName.isEmpty()) {

            System.out.println("Name cannot be empty.");

            return;
        }

        int travellers = readPositiveInt(
                "Enter number of travellers: ");

        System.out.println("\nSelect travel season:");

        System.out.println("1. Summer");
        System.out.println("2. Winter");
        System.out.println("3. Monsoon");
        System.out.println("4. Spring");

        int seasonChoice = readInt("Enter season choice: ");

        String season;

        switch (seasonChoice) {

            case 1:
                season = "Summer";
                break;

            case 2:
                season = "Winter";
                break;

            case 3:
                season = "Monsoon";
                break;

            case 4:
                season = "Spring";
                break;

            default:
                System.out.println("Invalid season choice.");
                return;
        }

        int days = readPositiveInt(
                "Enter number of trip days: ");

        System.out.print("Enter starting location: ");

        String startLocation = scanner.nextLine().trim();

        System.out.print("Enter destination: ");

        String destinationName = scanner.nextLine().trim();

        Destination destination = getDestination(destinationName);

        if (destination == null) {

            System.out.println("Destination not available.");

            return;
        }

        if (!destination.isSuitableForSeason(season)) {

            System.out.println(
                    "This destination is not recommended for "
                    + season + ".");

            return;
        }

        System.out.println("\nSelect transportation:");

        System.out.println("1. Bus");
        System.out.println("2. Train");
        System.out.println("3. Car");
        System.out.println("4. Bike");

        int transportChoice = readInt(
                "Enter transport choice: ");

        String transport;

        switch (transportChoice) {

            case 1:
                transport = "Bus";
                break;

            case 2:
                transport = "Train";
                break;

            case 3:
                transport = "Car";
                break;

            case 4:
                transport = "Bike";
                break;

            default:
                System.out.println("Invalid transport choice.");
                return;
        }

        double budget = readPositiveDouble(
                "Enter your total group budget: ");

        List<String> route = bfs.findRoute(
                graph,
                startLocation,
                destinationName
        );

        if (route.isEmpty()) {

            System.out.println("No route found.");

            return;
        }

        double estimatedCost = calculator.calculateTotalCost(
                destination,
                travellers,
                days,
                transport
        );

        Trip trip = new Trip(
                organizerName,
                travellers,
                season,
                days,
                startLocation,
                destinationName,
                transport,
                budget,
                estimatedCost,
                route
        );

        System.out.println("\n========== TRIP SUMMARY ==========");

        System.out.println("Organizer: " + organizerName);
        System.out.println("Travellers: " + travellers);
        System.out.println("Season: " + season);
        System.out.println("Duration: " + days + " days");
        System.out.println("Starting Location: " + startLocation);
        System.out.println("Destination: " + destinationName);
        System.out.println("Transport: " + transport);

        System.out.println(
                "Route: " + String.join(" -> ", route));

        System.out.println("Total Group Budget: Rs." + budget);

        System.out.println(
                "Estimated Group Cost: Rs." + estimatedCost);

        if (estimatedCost <= budget) {

            System.out.println("Budget Status: Within Budget");

            System.out.println(
                    "Remaining Budget: Rs."
                    + (budget - estimatedCost));

        } else {

            System.out.println("Budget Status: Budget Exceeded");

            System.out.println(
                    "Additional Amount Required: Rs."
                    + (estimatedCost - budget));
        }

        fileManager.saveTrip(trip);
    }

    // Find travel route
    private void findTravelRoute() {

        System.out.println("\n========== FIND TRAVEL ROUTE ==========");

        System.out.print("Enter starting location: ");

        String start = scanner.nextLine().trim();

        System.out.print("Enter destination: ");

        String destination = scanner.nextLine().trim();

        List<String> route = bfs.findRoute(
                graph,
                start,
                destination
        );

        if (route.isEmpty()) {

            System.out.println("No route found.");

        } else {

            System.out.println("\nShortest Available Route:");

            System.out.println(String.join(" -> ", route));

            System.out.println(
                    "Number of connections: "
                    + (route.size() - 1));
        }
    }

    // Read integer
    private int readInt(String message) {

        while (true) {

            System.out.print(message);

            String input = scanner.nextLine().trim();

            try {

                return Integer.parseInt(input);

            } catch (NumberFormatException e) {

                System.out.println(
                        "Please enter a valid whole number.");
            }
        }
    }

    // Read positive integer
    private int readPositiveInt(String message) {

        while (true) {

            int number = readInt(message);

            if (number > 0) {

                return number;
            }

            System.out.println(
                    "Enter a number greater than zero.");
        }
    }

    // Read positive decimal number
    private double readPositiveDouble(String message) {

        while (true) {

            System.out.print(message);

            String input = scanner.nextLine().trim();

            try {

                double number = Double.parseDouble(input);

                if (Double.isFinite(number) && number > 0) {

                    return number;
                }

                System.out.println(
                        "Enter a valid positive amount.");

            } catch (NumberFormatException e) {

                System.out.println(
                        "Please enter a valid amount.");
            }
        }
    }
}