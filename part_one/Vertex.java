package part_one;

/**
 * Represents a vertex (node) in the graph. 
 */
public class Vertex {
    public int id; // Unique identifier of the vertex
    public boolean isShop; // Whether this vertex is a shop

    /**
     * Constructor for Vertex
     * @param id        The unique identifier of the vertex. 
     * @param isShop    True if the vertex represents a shop, otherwise false.
     */
    public Vertex(int id, boolean isShop) {
        this.id = id;
        this.isShop = isShop;
    }

    @Override
    public String toString() {
        return "Vertex{" + "id=" + id + ", isShop=" + isShop + "}";
    }
    
}
