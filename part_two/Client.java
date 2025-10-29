package part_two;

/**
 * Represents a client requesting a taxi. 
 */
public class Client {
    public Vertex pickupLocation; // The location where the client calls a taxi
    public Company prefferedCompany; // The company the client prefers for their trip
    public boolean isPickedUp; // Whether the client has been picked up
    public Taxi assignedTaxi; // The taxi assigned to this client

    /**
     * Constructor for Client. 
     * 
     * @param pickupLocation The location from which the client calls a taxi. 
     * @param preferredCompany The company the client preferes for transport. 
     */
    public Client (Vertex pickupLocation, Company prefferedCompany) {
        this.pickupLocation = pickupLocation;
        this.prefferedCompany = prefferedCompany;
        this.isPickedUp = false;
        this.assignedTaxi = null;
    }

    /**
     * Assigns a taxi to the client. 
     * 
     * @param taxi The taxi that will pick up the client. 
     */
    public void assignTaxi(Taxi taxi) {
        if (taxi.company.equals(this.prefferedCompany)) {
            this.assignedTaxi = taxi;
            this.isPickedUp = true;
            System.out.println("Client at node " + pickupLocation.id + " assigned to Taxi from " + taxi.company.name);
        } else {
            System.out.println("Client at node " + pickupLocation.id + " rejected taxi from different company : " + taxi.company.name);
        }
    }

    @Override
    public String toString() {
        return "Client at " + pickupLocation.id + "(Prefers: " + prefferedCompany.name + ", PickedUp: " + isPickedUp + ")";
    }
    
}
