package part_two;

/**
 * Represents a shop in the simulation, associated with a company.
 */
public class Shop {
    public Vertex location;
    public Company company;

    /**
     * Constructor for Shop. 
     * 
     * @param location  The location of the shop. 
     * @param company   The company that owns this shop. 
     */
    public Shop(Vertex location, Company company) {
        this.location = location;
        this.company = company;
    }

    @Override
    public String toString() {
        return "Shop at " + location.id + "(" + company.name + ")";
    }
    
}
