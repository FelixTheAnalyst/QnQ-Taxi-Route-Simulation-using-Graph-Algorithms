package part_two;

import java.util.ArrayList;


/**
 * Represent a directed weighted graph
 */
public class Graph {
    public ArrayList<Vertex> vertices; // List of all vertices
    public ArrayList<Edge> edges; // List of all edges

    /**
     * Constructor for Graph. 
     */
    public Graph() {
        this.vertices = new ArrayList<>();
        this.edges = new ArrayList<>();
    }

    /**
     * Adds a vertex to the graph. 
     * 
     * @param id           The unique ID of the vertex. 
     * @param isShop       True if this vertex is a shop. 
     * @param isTaxiStand  True if taxis are stationed here. 
     * @param company      The company associated with this shop or taxi stand.
     */
    public void addVertex(int id, boolean isShop, boolean isTaxiStand, Company company) {
        vertices.add(new Vertex(id, isShop, isTaxiStand, company));
    }
        
    /**
     * Adds a directed edge between two vertices. 
     * 
     * @param sourceId The source vertex ID. 
     * @param destId   The destination vertex ID. 
     * @param weight   The cost of travel between them. 
     */
    public void addEdge(int sourceId, int destId, int weight) {
        Vertex source = getVertex(sourceId);
        Vertex destination = getVertex(destId);

        if (source != null && destination != null) {
            edges.add(new Edge(source, destination, weight));
        }
            
    }

    /** 
     * Updates the weight of an existing edge (for traffic changes).
     * 
     * @param sourceId  The source vertex ID. 
     * @param destId    The destination vertex ID. 
     * @param newWeight The new travel cost.
     */
    public void updateEdgeWeight(int sourceId, int destId, int newWeight) {
        for (Edge edge: edges) {
            if (edge.source.id == sourceId && edge.destination.id == destId) {
                edge.updateWeight(newWeight);
                return;
            }
        }
        System.out.println("Edge not found for update!");
    }

    /**
     * Finds a vertex by ID. 
     * 
     * @param id The ID of the vertex. 
     * @return The Vertex object, or null if not found. 
     */
    public Vertex getVertex(int id) {
        for (Vertex v : vertices) {
            if (v.id == id) return v;
        }

        return null;
    }


    
}
