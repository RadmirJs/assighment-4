import java.util.*;

public class WeightedGraph<T> {
    private final boolean directed;
    private final Set<Vertex<T>> vertices;
    
    public WeightedGraph(boolean directed) {
        this.directed = directed;
        this.vertices = new HashSet<>();
    }
    
    public void addVertex(Vertex<T> vertex) {
        vertices.add(vertex);
    }
    
    public void addEdge(Vertex<T> source, Vertex<T> destination, double weight) {
        if (!vertices.contains(source)) addVertex(source);
        if (!vertices.contains(destination)) addVertex(destination);
        
        source.addAdjacentVertex(destination, weight);
        if (!directed) {
            destination.addAdjacentVertex(source, weight);
        }
    }
    
    public Set<Vertex<T>> getVertices() {
        return vertices;
    }
    
    public List<Vertex<T>> getNeighbors(Vertex<T> vertex) {
        return new ArrayList<>(vertex.getAdjacentVertices().keySet());
    }
    
    public double getEdgeWeight(Vertex<T> source, Vertex<T> destination) {
        return source.getWeight(destination);
    }
    
    public boolean hasVertex(Vertex<T> vertex) {
        return vertices.contains(vertex);
    }
    
    public boolean hasEdge(Vertex<T> source, Vertex<T> destination) {
        return source.getAdjacentVertices().containsKey(destination);
    }
}