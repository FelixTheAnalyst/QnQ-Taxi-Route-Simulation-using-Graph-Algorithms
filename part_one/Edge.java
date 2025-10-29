package part_one;

/**
 * Represnts a weighted edge in the graph.
 */
public class Edge {
    public Vertex source;
    public Vertex destination;
    public int weight; // Cost to traverse the edge

    /**
     * Constructor for Edge. 
     * 
     * @param source        The starting vertex of the edge.
     * @param destination   The destination vertex of the edge.
     * @param weight        The cost to travel this edge. 
     */
    public Edge(Vertex source, Vertex destination, int weight) {
        this.source = source;
        this.destination = destination;
        this.weight = weight;
    }

    @Override
    public String toString() {
        return source.id + " -> " + destination.id + "(Cost: " + weight + ")";
    }
    
}
