import java.util.*;

public class DijkstraSearch<T> implements Search<T> {
    private final Map<Vertex<T>, Double> distances;
    private final Map<Vertex<T>, Vertex<T>> predecessors;
    private final Set<Vertex<T>> visited;
    private final WeightedGraph<T> graph;
    
    public DijkstraSearch(WeightedGraph<T> graph) {
        this.graph = graph;
        this.distances = new HashMap<>();
        this.predecessors = new HashMap<>();
        this.visited = new HashSet<>();
    }
    
    @Override
    public List<Vertex<T>> findPath(Vertex<T> source, Vertex<T> destination) {
        dijkstra(source);
        return getPath(destination);
    }
    
    private void dijkstra(Vertex<T> source) {
        distances.clear();
        predecessors.clear();
        visited.clear();
        
        for (Vertex<T> vertex : graph.getVertices()) {
            distances.put(vertex, Double.POSITIVE_INFINITY);
        }
        
        distances.put(source, 0.0);
        
        PriorityQueue<VertexDistance<T>> priorityQueue = new PriorityQueue<>();
        priorityQueue.add(new VertexDistance<>(source, 0.0));
        
        while (!priorityQueue.isEmpty()) {
            VertexDistance<T> current = priorityQueue.poll();
            Vertex<T> currentVertex = current.vertex;
            
            if (visited.contains(currentVertex)) {
                continue;
            }
            
            visited.add(currentVertex);
            
            for (Vertex<T> neighbor : graph.getNeighbors(currentVertex)) {
                double newDist = distances.get(currentVertex) + graph.getEdgeWeight(currentVertex, neighbor);
                
                if (newDist < distances.get(neighbor)) {
                    distances.put(neighbor, newDist);
                    predecessors.put(neighbor, currentVertex);
                    priorityQueue.add(new VertexDistance<>(neighbor, newDist));
                }
            }
        }
    }
    
    @Override
    public boolean hasPathTo(Vertex<T> destination) {
        return distances.containsKey(destination) && 
               distances.get(destination) < Double.POSITIVE_INFINITY;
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
    
    public double getDistance(Vertex<T> destination) {
        return distances.getOrDefault(destination, Double.POSITIVE_INFINITY);
    }
    
    private static class VertexDistance<T> implements Comparable<VertexDistance<T>> {
        private final Vertex<T> vertex;
        private final double distance;
        
        public VertexDistance(Vertex<T> vertex, double distance) {
            this.vertex = vertex;
            this.distance = distance;
        }
        
        @Override
        public int compareTo(VertexDistance<T> other) {
            return Double.compare(this.distance, other.distance);
        }
    }
}