import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

public abstract class Search<V> {
    protected Vertex<V> source;
    protected Map<Vertex<V>, Vertex<V>> edgeTo; // tracks path parent pointers

    public Search(Vertex<V> source) {
        this.source = source;
        this.edgeTo = new HashMap<>();
    }

    public boolean hasPathTo(Vertex<V> target) {
        return edgeTo.containsKey(target) || target.equals(source);
    }

    public List<Vertex<V>> pathTo(Vertex<V> target) {
        if (!hasPathTo(target)) return null;

        List<Vertex<V>> path = new ArrayList<>();
        for (Vertex<V> x = target; x != null; x = edgeTo.get(x)) {
            path.add(x);
        }
        Collections.reverse(path);
        return path;
    }
}