package part_one;

import java.util.Scanner;

/**
 * The main simulation for the QnQ Taxi Service. 
 */
public class SimulatorOne {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Graph graph = new Graph();

        System.out.println("Enter number of nodes");
        int numNodes = scanner.nextInt();

        for (int i=0; i<numNodes; i++) {
            graph.addVertex(i, false);
        }

        System.out.println("Enter number of shops");
        int numShops = scanner.nextInt();

        for (int i=0; i<numShops; i++) {
            int shopId = scanner.nextInt();
            graph.getVertex(shopId).isShop = true;
        }

        System.out.println("Enter number of elements");
        int numClients = scanner.nextInt();
        
        for (int i=0; i<numClients; i++) {
            int clientId = scanner.nextInt();
            Client client = new Client(graph.getVertex(clientId));
            System.out.println("Client at node: " + client.pickupLocation.id);
        }

        scanner.close();
    }

}
