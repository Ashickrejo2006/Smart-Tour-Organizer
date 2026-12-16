import java.util.*;

public class Graph {

    private Map<String, List<String>> adjacencyList;
    private Map<String, String> locationNames;

    public Graph() {

        adjacencyList = new LinkedHashMap<>();
        locationNames = new HashMap<>();
    }

    private String normalize(String name) {

        return name.trim().toLowerCase(Locale.ROOT);
    }

    public void addDestination(String destination) {

        String key = normalize(destination);

        if (!adjacencyList.containsKey(key)) {

            adjacencyList.put(key, new ArrayList<>());

            locationNames.put(key, destination.trim());
        }
    }

    public void addRoute(String source, String destination) {

        addDestination(source);
        addDestination(destination);

        String sourceKey = normalize(source);
        String destinationKey = normalize(destination);

        if (!adjacencyList.get(sourceKey).contains(destinationKey)) {

            adjacencyList.get(sourceKey).add(destinationKey);
        }

        if (!adjacencyList.get(destinationKey).contains(sourceKey)) {

            adjacencyList.get(destinationKey).add(sourceKey);
        }
    }

    public List<String> getNeighbours(String location) {

        String key = normalize(location);

        if (adjacencyList.containsKey(key)) {

            return adjacencyList.get(key);
        }

        return new ArrayList<>();
    }

    public boolean containsDestination(String destination) {

        return adjacencyList.containsKey(normalize(destination));
    }

    public String getCanonicalName(String location) {

        String key = normalize(location);

        return locationNames.getOrDefault(key, location);
    }

    public void displayGraph() {

        System.out.println("\n========== AVAILABLE ROUTES ==========");

        for (String location : adjacencyList.keySet()) {

            System.out.print(getCanonicalName(location) + " -> ");

            List<String> neighbours = adjacencyList.get(location);

            for (int i = 0; i < neighbours.size(); i++) {

                System.out.print(
                        getCanonicalName(neighbours.get(i))
                );

                if (i < neighbours.size() - 1) {
                    System.out.print(", ");
                }
            }

            System.out.println();
        }
    }
}