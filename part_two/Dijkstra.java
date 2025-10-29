package part_two;

import java.util.PriorityQueue;

/**
 * Implements Dijkstra's Algorithm to find the shortest path.
 */
public class Dijkstra {
    /**
     * Finds the shortest path using Dijkstra's algorithm.
     * 
     * @param graph         The graph representation. 
     * @param start         The starting vertex. 
     * @param targetCompany The company the taxi must stay within (if applicable).
     */
    public static void findShortestPath(Graph graph, Vertex start, Company targetCompany) {
        PriorityQueue<PathNode> queue = new PriorityQueue<>((p1,p2) -> Integer.compare(p1.cost, p2.cost));
        queue.add(new PathNode(start, 0));

        while (!queue.isEmpty()) {
            PathNode current = queue.poll();
            Vertex currentVertex = current.vertex;

            System.out.println("Visiting vertex: " + currentVertex.id);
            
            for (Edge edge: graph.edges) {
                if (edge.source.equals(currentVertex)) {
                    Vertex nextVertex = edge.destination;

                    // Enforce company-based restrictions
                    if (targetCompany != null && nextVertex.company != null && !nextVertex.company.equals(targetCompany)) {
                        continue; // Ship if the shop is from another company
                    }

                    int newCost = current.cost + edge.weight;
                    queue.add(new PathNode(nextVertex, newCost));
                }
            }
            
        }
    }

    /**
     * Helper class for managing priority queue nodes in Dijkstra's algorithm. 
     */
    private static class PathNode {
        Vertex vertex;
        int cost;

        /**
         * Constructure for PathNode. 
         * 
         * @param vertex The vertex in the path. 
         * @param cost   The cost to reach this vertex. 
         */
        public PathNode(Vertex vertex, int cost) {
            this.vertex = vertex;
            this.cost = cost;
        }
    }
    
}
