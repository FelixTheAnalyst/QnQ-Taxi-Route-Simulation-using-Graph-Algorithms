package part_one;

import java.util.ArrayList;

/**
 * Represeents a directed weighted graph.
 */
public class Graph {

    public ArrayList<Vertex> vertices; // List of all vertices
    public ArrayList<Edge> edges; // List of all edges

    /**
     * Constructor for Graph
     */
    public Graph() {
        this.vertices = new ArrayList<>();
        this.edges = new ArrayList<>();
    }

    /**
     * Adds a vertex to the graph.
     * 
     * @param id        The unique ID of the vertex.
     * @param isShop    True if this vertex is a shop.
     */
    public void addVertex(int id, boolean isShop) {
        vertices.add(new Vertex(id, isShop));
    }

    /**
     * Adds directed edge between two vertices. 
     * 
     * @param sourceId  The source vertex ID. 
     * @param destId    The destination vertex ID. 
     * @param weight    The cost of travel between them. 
     */
    public void addEdge(int sourceId, int destId, int weight) {
        Vertex source = getVertex(sourceId);
        Vertex destination = getVertex(destId);
        
        if (source != null && destination != null) {
            edges.add(new Edge(source, destination, weight));
        }
    }

    /**
     * Finds a vertex by ID. 
     * @param id The ID of the vertex. 
     * @return The Vertex object, or null if found. 
     */
    public Vertex getVertex(int id) {
        for (Vertex v: vertices) {
            if (v.id == id) return v;
        }

        return null;
    }
    
    
}
