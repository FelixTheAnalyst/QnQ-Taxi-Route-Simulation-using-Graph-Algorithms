package part_two;

/**
 * Handles real-time traffic updates affecting graph eadge weights.
 */
public class TrafficUpdate {
    private Graph graph;

    /**
     * Constructor for TrafficUpdate. 
     * 
     * @param graph The graph that the updates will be applied to. 
     */
    public TrafficUpdate(Graph graph) {
        this.graph = graph;
    }

    /**
     * Updates the weight of an existing edge to simulate traffic changes.
     * 
     * @param sourceId  The source vertex ID. 
     * @param destId    The destinaion vertext ID. 
     * @param newWeight The new travel cost. 
     */
    public void updateEdgeWeight(int sourceId, int destId, int newWeight) {
        for (Edge edge : graph.edges) {
            if (edge.source.id == sourceId && edge.destination.id == destId) {
                edge.weight = newWeight;
                System.out.println("Traffic updated: " + sourceId + " -> " + destId + " now costs " + newWeight );
                return;
            }
        }
        System.out.println("Edge not found!");
    }

    
}
