import java.util.Map;
import java.util.HashMap;
import java.util.Collection;

public class WeightedGraph<V> {
    private Map<V, Vertex<V>> vertices;

    public WeightedGraph() {
        this.vertices = new HashMap<>();
    }

    public void addVertex(V data) {
        vertices.putIfAbsent(data, new Vertex<>(data));
    }

    public Vertex<V> getVertex(V data) {
        return vertices.get(data);
    }

    public void addEdge(V source, V dest, double weight) {
        addVertex(source);
        addVertex(dest);

        Vertex<V> sourceVertex = vertices.get(source);
        Vertex<V> destVertex = vertices.get(dest);

        sourceVertex.addAdjacentVertex(destVertex, weight);
        // Uncomment below if your graph is undirected:
        // destVertex.addAdjacentVertex(sourceVertex, weight);
    }

    public Collection<Vertex<V>> getVertices() {
        return vertices.values();
    }
}