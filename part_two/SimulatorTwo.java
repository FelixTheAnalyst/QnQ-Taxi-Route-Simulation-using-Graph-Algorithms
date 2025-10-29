package part_two;

import java.util.ArrayList; 
import java.util.PriorityQueue;
import java.util.Scanner;

/**
 * The enhanced taxi simulation for Part Two (advanced features).
 */
public class SimulatorTwo {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Graph graph = new Graph();
        ArrayList<Taxi> taxis = new ArrayList<>();
        ArrayList<Client> clients = new ArrayList<>();
        ArrayList<Shop> shops = new ArrayList<>();

        // === Step 1: Read number of nodes (locations) ===
        System.out.println("Enter number of nodes:");
        int numNodees = scanner.nextInt();

        for (int i=0; i<numNodees; i++) {
            graph.addVertex(i, false, false, null);
        }

        // === Step 2: Read shop locations & assign companies ===
        System.out.println("Enter the number of shops: ");
        int numShops = scanner.nextInt();

        for (int i=0; i<numShops; i++) {
            int shopId = scanner.nextInt();
            Company shopCompany = new Company("ShopCo" + i);
            Shop shop = new Shop(graph.getVertex(shopId), shopCompany);
            shops.add(shop);
            graph.getVertex(shopId).isShop = true; 
            graph.getVertex(shopId).company = shopCompany;
        }

        // === Step 3: Read taxi details (location, capacity, company) ===
        System.out.println("Enter number of taxis: ");
        int numTaxis = scanner.nextInt();

        for (int i=0; i<numTaxis; i++) {
            int taxiLocation = scanner.nextInt();
            int taxiCapacity = scanner.nextInt();
            Company taxiCompany = new Company("TaxiCo" + i);
            Taxi taxi = new Taxi(graph.getVertex(taxiLocation), taxiCapacity, taxiCompany);
            taxis.add(taxi);
            graph.getVertex(taxiLocation).isTaxiStand = true;
        }

        // === Step 4: Read client details (location, preffered shop company) ===
        System.out.println("Enter number of clients: ");
        int numClients = scanner.nextInt();

        for (int i=0; i<numClients; i++) {
            int clientId = scanner.nextInt();
            int preferredShopIndex = scanner.nextInt() % shops.size(); // Assign a valid shop company
            Company prefferedCompany = shops.get(preferredShopIndex).company;
            clients.add(new Client(graph.getVertex(clientId), prefferedCompany));
        }

        // === Step 5: Read traffic updates ===
        System.out.println("Enter number of traffic updates:");
        int numTrafficUpdates = scanner.nextInt();
        TrafficUpdate trafficUpdate = new TrafficUpdate(graph);

        for (int i=0; i<numTrafficUpdates; i++){
            int from = scanner.nextInt();
            int to = scanner.nextInt();
            int newWeight = scanner.nextInt();
            trafficUpdate.updateEdgeWeight(from, to, newWeight);
        }

        // === Step 6: Process each client ==
        for (Client client : clients) {
            processClient(graph, taxis, shops, client);
        }

        scanner.close();
    }

    /**
     * Processses a client's request by assigning them a taxi and finding the shortest path.
     * 
     * @param graph The city graph.
     * @param taxis List of available taxis.
     * @param shops List of shops.
     * @param client The client making the request.
     */
    public static void processClient(Graph graph, ArrayList<Taxi> taxis, ArrayList<Shop> shops, Client client) {
        Taxi bestTaxi = findBestTaxi(graph, taxis, client);

        if (bestTaxi != null) {
            bestTaxi.pickUpClient(client);
            client.assignTaxi(bestTaxi);
            Shop bestShop = findBestShop(graph, shops, client.prefferedCompany);

            if (bestShop != null) {
                System.out.println("Client at node " + client.pickupLocation.id + "is taken to shop at node " + bestShop.location.id);
                bestTaxi.dropOffClients();
            } else {
                System.out.println("No valid shop found for client at node " + client.pickupLocation.id);
            }
        } else {
            System.out.println("No available taxi for client at node" + client.pickupLocation.id);
        }

    }
        
    /**
     * Finds the best available taxi for a client considering company restrictions. 
     * 
     * @param graph The city graph.
     * @param taxis List of available taxis.
     * @param client The client requesting a ride.
     * @return The best taxi or null if none are availble.
     */
    public static Taxi findBestTaxi(Graph graph, ArrayList<Taxi> taxis, Client client) {
        PriorityQueue<Taxi> taxiQueue = new PriorityQueue<>((t1, t2) -> Integer.compare(t1.location.id, t2.location.id));

        for (Taxi taxi : taxis) {
            if (taxi.company.equals(client.prefferedCompany) && taxi.passengers.size() < taxi.capacity) {
                taxiQueue.add(taxi);
            }
        }

        return taxiQueue.isEmpty() ? null : taxiQueue.poll();
    }

    /**
     * Finds the best available shop for a client, considering company restrictions. 
     * 
     * @param graph            The city graph. 
     * @param shops            List of available shops. 
     * @param preferredCompany The company the client prefers. 
     * @return The best shop or null if none are available. 
     */
    public static Shop findBestShop(Graph graph, ArrayList<Shop> shops, Company preferredCompany) {
        for (Shop shop : shops) {
            if (shop.company.equals(preferredCompany))
                return shop;
        }

        return null;
    }
        
        
    
}
