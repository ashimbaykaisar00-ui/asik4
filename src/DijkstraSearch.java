import java.util.PriorityQueue;
import java.util.Map;
import java.util.HashMap;
import java.util.Comparator;

public class DijkstraSearch<V> extends Search<V> {
    private Map<Vertex<V>, Double> distTo; // Tracks cumulative weights

    public DijkstraSearch(WeightedGraph<V> graph, V sourceData) {
        super(graph.getVertex(sourceData));
        this.distTo = new HashMap<>();

        if (this.source != null) {
            // Initialize distances to infinity
            for (Vertex<V> vertex : graph.getVertices()) {
                distTo.put(vertex, Double.POSITIVE_INFINITY);
            }
            dijkstra();
        }
    }

    private void dijkstra() {
        distTo.put(source, 0.0);

        // Priority queue ordered ascending by current known path weight distance
        PriorityQueue<Vertex<V>> pq = new PriorityQueue<>(Comparator.comparingDouble(v -> distTo.get(v)));
        pq.add(source);

        while (!pq.isEmpty()) {
            Vertex<V> current = pq.poll();

            for (Map.Entry<Vertex<V>, Double> entry : current.getAdjacentVertices().entrySet()) {
                Vertex<V> neighbor = entry.getKey();
                double weight = entry.getValue();

                double newDist = distTo.get(current) + weight;

                // Relaxation check
                if (newDist < distTo.get(neighbor)) {
                    distTo.put(neighbor, newDist);
                    edgeTo.put(neighbor, current);

                    // Re-enqueue to re-sort with updated distance value
                    pq.remove(neighbor);
                    pq.add(neighbor);
                }
            }
        }
    }

    public double getDistanceTo(Vertex<V> target) {
        return distTo.getOrDefault(target, Double.POSITIVE_INFINITY);
    }
}