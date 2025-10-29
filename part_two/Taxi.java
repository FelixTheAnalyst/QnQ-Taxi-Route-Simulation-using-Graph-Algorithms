package part_two;

import java.util.LinkedList;
import java.util.Queue;

/**
 * Represents a taxi in the simulation, capable of carrying multiple clients.
 */
public class Taxi {
    public Vertex location;
    public Queue<Client> passengers;
    public int capacity;
    public Company company;

    /** Constructor for Taxi. 
     * 
     * @param location The initial location of the taxi. 
     * @param capacity The maximum number of clients the taxi can carry. 
     * @param company  The company that owns this taxi. 
     */
    public Taxi(Vertex location, int capacity, Company company) {
        this.location = location;
        this.capacity = capacity;
        this.company = company;
        this.passengers = new LinkedList<>();
    } 

    /**
     * Picks up a client if there is available space.
     * 
     * @param client The client to pick up.
     * @return True if the client was pick up, false otherwise.
     */
    public boolean pickUpClient(Client client) {
        if(passengers.size() < capacity) {
            passengers.add(client);
            return true;
        }

        return false;
    }

    /**
     * Drops of all clients at a shop. 
     */
    public void dropOffClients() {
        passengers.clear();
    }

    @Override
    public String toString() {
        return "Taxi at " + location.id + " | Capacity: " + passengers.size() + "/" + capacity;
    }
    
}
