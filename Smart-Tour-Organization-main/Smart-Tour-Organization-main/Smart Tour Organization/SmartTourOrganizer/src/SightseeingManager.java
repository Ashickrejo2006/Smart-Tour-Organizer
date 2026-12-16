import java.util.*;
public class SightseeingManager {
    private final Map<String,List<TouristPlace>> attractions = new LinkedHashMap<>();
    public SightseeingManager() {
        add("Ooty", "Botanical Garden", "Famous garden with many plant varieties"); add("Ooty", "Ooty Lake", "Boating and lakeside views");
        add("Kodaikanal", "Coaker's Walk", "Scenic walking path"); add("Kodaikanal", "Bryant Park", "Flower garden");
        add("Munnar", "Tea Museum", "Learn about tea processing"); add("Munnar", "Eravikulam National Park", "Mountain and wildlife views");
        add("Manali", "Solang Valley", "Mountain activities and scenery"); add("Manali", "Hadimba Temple", "Historic wooden temple");
        add("Coorg", "Abbey Falls", "Waterfall surrounded by greenery"); add("Coorg", "Raja's Seat", "Popular sunset viewpoint");
        add("Wayanad", "Edakkal Caves", "Rock shelters with ancient carvings"); add("Wayanad", "Banasura Sagar Dam", "Scenic reservoir");
        add("Jaipur", "Amber Fort", "Historic hilltop fort"); add("Jaipur", "Hawa Mahal", "Iconic palace facade");
        add("Mysore", "Mysore Palace", "Royal palace"); add("Mysore", "Chamundi Hills", "Hilltop temple and city views");
    }
    private void add(String city,String name,String desc) { attractions.computeIfAbsent(city,k->new ArrayList<>()).add(new TouristPlace(name,desc)); }
    public void displayAttractions(String destination) {
        System.out.println("\nTOURIST ATTRACTIONS IN " + destination.toUpperCase());
        List<TouristPlace> list=attractions.get(destination);
        if (list==null) { System.out.println("No attraction information available."); return; }
        for (TouristPlace p:list) System.out.println(p);
    }
    public void displayPackages(String destination,int travellers,int days,double budget) {
        System.out.println("\nSAMPLE TOUR PACKAGE IDEAS FOR " + destination);
        double perPerson=budget/Math.max(1,travellers);
        System.out.printf("Your group budget per traveller: Rs.%.2f%n",perPerson);
        System.out.println("Basic: sightseeing + budget stay (customize after checking actual prices).");
        System.out.println("Standard: sightseeing + comfortable stay + meals.");
        System.out.println("Duration: " + days + " days. These are sample ideas, not bookable packages.");
    }
}
