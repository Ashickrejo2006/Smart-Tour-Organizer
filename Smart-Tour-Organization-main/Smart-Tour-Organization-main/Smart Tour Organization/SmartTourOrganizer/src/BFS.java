import java.util.*;
public class BFS {
    public List<String> findRoute(Graph graph, String start, String end) {
        if (start.equalsIgnoreCase(end)) return Arrays.asList(start);
        Queue<String> queue = new LinkedList<>();
        Map<String,String> previous = new HashMap<>();
        Set<String> visited = new HashSet<>();
        queue.add(start); visited.add(start);
        while (!queue.isEmpty()) {
            String current=queue.remove();
            for (String next : graph.neighbours(current)) {
                if (visited.add(next)) {
                    previous.put(next,current);
                    if (next.equalsIgnoreCase(end)) {
                        LinkedList<String> path=new LinkedList<>();
                        String step=end;
                        while (step!=null) { path.addFirst(step); step=previous.get(step); }
                        return path;
                    }
                    queue.add(next);
                }
            }
        }
        return new ArrayList<>();
    }
}
