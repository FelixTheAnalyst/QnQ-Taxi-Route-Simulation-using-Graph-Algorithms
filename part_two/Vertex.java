package part_two;

/**
 * Represent a vertex (node) in the graph.
 */
public class Vertex {
    public int id; // Unique identifier of the vertex
    public boolean isShop; // Whether this vertex is a shop
    public boolean isTaxiStand; // Whether taxis are initially stationed here
    public Company company; // The company that owns the shop/taxi stand

    /**
     * Constructor for Vertex. 
     * 
     * @param id            The unique identifier of the vertex. 
     * @param isShop        True if the vertex represents a shop. 
     * @param isTaxiStand   True if taxis are stationed here. 
     * @param company       The company associated with this vertex (optional).
     */
    public Vertex(int id, boolean isShop, boolean isTaxiStand, Company company) {
        this.id = id;
        this.isShop = isShop;
        this.isTaxiStand = isTaxiStand;
        this.company = company;
    }

    @Override
    public String toString() {
        return "Vertex {" + "id=" + id + ", isShop=" + isShop + ", isTaxiStand=" + isTaxiStand + 
        ", company=" + (company != null ? company.name : "None") + "}";
    }
    
}
