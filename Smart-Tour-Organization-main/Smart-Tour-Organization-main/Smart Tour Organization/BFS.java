import java.util.*;

public class BFS {

    public List<String> findRoute(
            Graph graph,
            String start,
            String destination) {

        List<String> route = new ArrayList<>();

        if (!graph.containsDestination(start)
                || !graph.containsDestination(destination)) {

            return route;
        }

        String startKey = start.trim().toLowerCase(Locale.ROOT);

        String destinationKey =
            destination.trim().toLowerCase(Locale.ROOT);

        Queue<String> queue = new LinkedList<>();

        Set<String> visited = new HashSet<>();

        Map<String, String> parent = new HashMap<>();

        queue.add(startKey);

        visited.add(startKey);

        boolean found = false;

        while (!queue.isEmpty()) {

            String current = queue.poll();

            if (current.equals(destinationKey)) {

                found = true;
                break;
            }

            for (String neighbour : graph.getNeighbours(current)) {

                if (!visited.contains(neighbour)) {

                    visited.add(neighbour);

                    parent.put(neighbour, current);

                    queue.add(neighbour);
                }
            }
        }

        if (!found) {

            return route;
        }

        String current = destinationKey;

        while (current != null) {

            route.add(graph.getCanonicalName(current));

            current = parent.get(current);
        }

        Collections.reverse(route);

        return route;
    }
}