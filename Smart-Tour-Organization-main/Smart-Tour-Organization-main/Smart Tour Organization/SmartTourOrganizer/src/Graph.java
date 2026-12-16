import java.util.*;
public class Graph {
    private final Map<String, List<String>> edges = new LinkedHashMap<>();
    public void addRoute(String a, String b) {
        edges.computeIfAbsent(a, k -> new ArrayList<>()).add(b);
        edges.computeIfAbsent(b, k -> new ArrayList<>()).add(a);
    }
    public Set<String> getLocations() { return edges.keySet(); }
    public List<String> neighbours(String place) { return edges.getOrDefault(place, Collections.emptyList()); }
    public void displayRoutes() {
        System.out.println("\nAVAILABLE SAMPLE ROUTES");
        for (String place : edges.keySet()) System.out.println(place + " -> " + String.join(", ", edges.get(place)));
        System.out.println("Note: These are demonstration connections, not live road directions.");
    }
}
