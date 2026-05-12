import java.util.*;

public class BreadthFirstSearch<T> implements Search<T> {
    private final Map<Vertex<T>, Vertex<T>> predecessors;
    private final Set<Vertex<T>> visited;
    private final WeightedGraph<T> graph;
    
    public BreadthFirstSearch(WeightedGraph<T> graph) {
        this.graph = graph;
        this.predecessors = new HashMap<>();
        this.visited = new HashSet<>();
    }
    
    @Override
    public List<Vertex<T>> findPath(Vertex<T> source, Vertex<T> destination) {
        bfs(source);
        return getPath(destination);
    }
    
    private void bfs(Vertex<T> source) {
        Queue<Vertex<T>> queue = new LinkedList<>();
        visited.clear();
        predecessors.clear();
        
        visited.add(source);
        queue.add(source);
        
        while (!queue.isEmpty()) {
            Vertex<T> current = queue.poll();
            
            for (Vertex<T> neighbor : graph.getNeighbors(current)) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    predecessors.put(neighbor, current);
                    queue.add(neighbor);
                }
            }
        }
    }
    
    @Override
    public boolean hasPathTo(Vertex<T> destination) {
        return visited.contains(destination);
    }
    
    @Override
    public List<Vertex<T>> getPath(Vertex<T> destination) {
        List<Vertex<T>> path = new LinkedList<>();
        Vertex<T> current = destination;
        
        while (current != null) {
            path.add(0, current);
            current = predecessors.get(current);
        }
        
        return path.size() > 1 ? path : Collections.emptyList();
    }
}