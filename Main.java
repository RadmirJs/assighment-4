public class Main {
    public static void main(String[] args) {
        // Create vertices
        Vertex<String> almaty = new Vertex<>("Almaty");
        Vertex<String> astana = new Vertex<>("Astana");
        Vertex<String> shymkent = new Vertex<>("Shymkent");
        Vertex<String> karaganda = new Vertex<>("Karaganda");
        Vertex<String> pavlodar = new Vertex<>("Pavlodar");
        
        // Create weighted graph (undirected)
        WeightedGraph<String> graph = new WeightedGraph<>(false);
        
        // Add edges
        graph.addEdge(almaty, astana, 1200);
        graph.addEdge(almaty, shymkent, 700);
        graph.addEdge(astana, karaganda, 200);
        graph.addEdge(astana, pavlodar, 450);
        graph.addEdge(shymkent, astana, 1500);
        graph.addEdge(karaganda, pavlodar, 300);
        
        // Test BFS
        System.out.println("=== BFS Search ===");
        BreadthFirstSearch<String> bfs = new BreadthFirstSearch<>(graph);
        
        System.out.println("BFS Path from Almaty to Pavlodar:");
        var bfsPath = bfs.findPath(almaty, pavlodar);
        if (!bfsPath.isEmpty()) {
            for (int i = 0; i < bfsPath.size(); i++) {
                System.out.print(bfsPath.get(i).getData());
                if (i < bfsPath.size() - 1) System.out.print(" -> ");
            }
            System.out.println();
        } else {
            System.out.println("No path found!");
        }
        
        // Test Dijkstra
        System.out.println("\n=== Dijkstra Search ===");
        DijkstraSearch<String> dijkstra = new DijkstraSearch<>(graph);
        
        System.out.println("Dijkstra Path from Almaty to Pavlodar:");
        var dijkstraPath = dijkstra.findPath(almaty, pavlodar);
        if (!dijkstraPath.isEmpty()) {
            for (int i = 0; i < dijkstraPath.size(); i++) {
                System.out.print(dijkstraPath.get(i).getData());
                if (i < dijkstraPath.size() - 1) System.out.print(" -> ");
            }
            System.out.println();
            System.out.println("Total distance: " + dijkstra.getDistance(pavlodar) + " km");
        } else {
            System.out.println("No path found!");
        }
        
        // Additional test: Path from Shymkent to Karaganda
        System.out.println("\n=== Dijkstra from Shymkent to Karaganda ===");
        var anotherPath = dijkstra.findPath(shymkent, karaganda);
        if (!anotherPath.isEmpty()) {
            for (int i = 0; i < anotherPath.size(); i++) {
                System.out.print(anotherPath.get(i).getData());
                if (i < anotherPath.size() - 1) System.out.print(" -> ");
            }
            System.out.println();
            System.out.println("Total distance: " + dijkstra.getDistance(karaganda) + " km");
        }
    }
}