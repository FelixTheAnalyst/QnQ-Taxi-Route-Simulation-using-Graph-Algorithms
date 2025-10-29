package part_one;

import java.util.PriorityQueue;

/**
 * Implements Dijsktra's Algorithm to find the shortest path.
 */
public class Dijkstra {
    /**
     * Finds the shortest path using Dijkstra's algorithm.
     * 
     * @param graph The graph representation.
     * @param start The starting vertex.
     */
    public static void findShortestPath(Graph graph, Vertex start) {
        PriorityQueue<Vertex> queue = new PriorityQueue<>((v1, v2) -> Integer.compare(v1.id, v2.id));
        queue.add(start);

        while (!queue.isEmpty()) {
            Vertex current = queue.poll();
            System.out.println("Visiting vertex: " + current.id);
            // Process edges
        }
    }
    
}
