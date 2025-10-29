package part_one;

/**
 * Represents a client requesting a taxi.
 */
public class Client {
    public Vertex pickupLocation;

    /**
     * Constructor for Client. 
     * 
     * @param pickupLocation The location from which the client calls a taxi. 
     */
    public Client(Vertex pickupLocation) {
        this.pickupLocation = pickupLocation;
    }
    
}
