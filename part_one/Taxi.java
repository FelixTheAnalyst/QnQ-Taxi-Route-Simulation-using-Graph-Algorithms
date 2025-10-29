package part_one;


/**
 * Represents a taxi in simulation.
 */
public class Taxi {
    public Vertex location;

    /**
     * Constructor for Taxi. 
     * 
     * @param location The initial location of the taxi. 
     */
    public Taxi(Vertex location) {
        this.location = location;
    }

    @Override
    public String toString() {
        return "Taxi at " + location.id;
    }
    
}
