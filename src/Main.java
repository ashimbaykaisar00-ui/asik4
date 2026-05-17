import java.util.List;

public class Main {
    public static void main(String[] args) {
        WeightedGraph<String> graph = new WeightedGraph<>();

        // Setting up paths with custom weights
        graph.addEdge("Astana", "Almaty", 1200.0);
        graph.addEdge("Astana", "Shymkent", 1500.0);
        graph.addEdge("Almaty", "Shymkent", 200.0);
        graph.addEdge("Almaty", "Aktau", 2500.0);
        graph.addEdge("Shymkent", "Aktau", 1800.0);

        Vertex<String> startNode = graph.getVertex("Astana");
        Vertex<String> endNode = graph.getVertex("Aktau");

        System.out.println("--- Testing Breadth First Search ---");
        BreadthFirstSearch<String> bfs = new BreadthFirstSearch<>(graph, "Astana");
        List<Vertex<String>> bfsPath = bfs.pathTo(endNode);
        System.out.println("BFS Path from Astana to Aktau: " + bfsPath);

        System.out.println("\n--- Testing Dijkstra Search ---");
        DijkstraSearch<String> dijkstra = new DijkstraSearch<>(graph, "Astana");
        List<Vertex<String>> dijkstraPath = dijkstra.pathTo(endNode);
        System.out.println("Dijkstra Path from Astana to Aktau: " + dijkstraPath);
        System.out.println("Total Shortest Weight Cost: " + dijkstra.getDistanceTo(endNode));
    }
}