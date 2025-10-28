import java.util.*;

public class Graph {
    private Map<String, List<Edge>> adjList;

    // Inner Edge class
    static class Edge {
        String destination;
        int distance;
        Edge(String destination, int distance) {
            this.destination = destination;
            this.distance = distance;
        }
    }

    // Constructor
    public Graph() {
        adjList = new HashMap<>();
    }

    // Add vertex
    public void addVertex(String location) {
        adjList.putIfAbsent(location, new ArrayList<>());
    }

    // Add edge (bi-directional)
    public void addEdge(String source, String destination, int distance) {
        addVertex(source);
        addVertex(destination);
        adjList.get(source).add(new Edge(destination, distance));
        adjList.get(destination).add(new Edge(source, distance));
    }

    // Display graph
    public void displayGraph() {
        System.out.println("------ Location Graph ------");
        for (String node : adjList.keySet()) {
            System.out.print(node + " -> ");
            for (Edge edge : adjList.get(node)) {
                System.out.print(edge.destination + " (" + edge.distance + " km), ");
            }
            System.out.println();
        }
        System.out.println("-----------------------------");
    }

    // 🧭 Dijkstra's Algorithm (returns distance map from a start node)
    public Map<String, Integer> dijkstra(String start) {
        Map<String, Integer> distances = new HashMap<>();
        PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingInt(distances::get));

        for (String node : adjList.keySet()) {
            distances.put(node, Integer.MAX_VALUE);
        }
        distances.put(start, 0);
        pq.add(start);

        while (!pq.isEmpty()) {
            String current = pq.poll();
            int currentDist = distances.get(current);

            for (Edge edge : adjList.getOrDefault(current, new ArrayList<>())) {
                int newDist = currentDist + edge.distance;
                if (newDist < distances.get(edge.destination)) {
                    distances.put(edge.destination, newDist);
                    pq.add(edge.destination);
                }
            }
        }
        return distances;
    }

    // 🧩 New helper: returns shortest distance between two specific locations
    public int shortestPath(String start, String end) {
        if (!adjList.containsKey(start) || !adjList.containsKey(end))
            return Integer.MAX_VALUE; // invalid nodes

        Map<String, Integer> distMap = dijkstra(start);
        return distMap.getOrDefault(end, Integer.MAX_VALUE);
    }
}
