/**
 Given a weighted directed graph, find the shortest distances from a source
 vertex to all other vertices, detecting negative-weight cycles.

 Approach: DP

 - Time Complexity: O(V * E)
 - Space Complexity: O(V)
 **/

import java.util.Arrays;

public class Bellman_Ford {

    static class Edge {
        int src;
        int dest;
        int weight;

        Edge(int src, int dest, int weight) {
            this.src = src;
            this.dest = dest;
            this.weight = weight;
        }
    }

    public static int[] bellmanFord(int V, Edge[] edges, int source) {

        int[] dist = new int[V];
        Arrays.fill(dist, Integer.MAX_VALUE);

        dist[source] = 0;

        // Relax all edges V - 1 times
        for (int i = 0; i < V - 1; i++) {

            boolean updated = false;

            for (Edge edge : edges) {

                if (dist[edge.src] != Integer.MAX_VALUE
                        && (long) dist[edge.src] + edge.weight < dist[edge.dest]) {

                    dist[edge.dest] = (int) ((long) dist[edge.src] + edge.weight);
                    updated = true;
                }
            }

            if (!updated) {
                break;
            }
        }

        // Detect a reachable negative-weight cycle
        for (Edge edge : edges) {

            if (dist[edge.src] != Integer.MAX_VALUE
                    && (long) dist[edge.src] + edge.weight < dist[edge.dest]) {

                System.out.println("Graph contains a negative-weight cycle.");
                return null;
            }
        }

        return dist;
    }

    public static void main(String[] args) {

        int V = 5;

        Edge[] edges = {
                new Edge(0, 1, -1),
                new Edge(0, 2, 4),
                new Edge(1, 2, 3),
                new Edge(1, 3, 2),
                new Edge(1, 4, 2),
                new Edge(3, 2, 5),
                new Edge(3, 1, 1),
                new Edge(4, 3, -3)
        };

        int source = 0;

        int[] dist = bellmanFord(V, edges, source);

        if (dist != null) {
            System.out.println("Shortest distances from source " + source + ":");

            for (int i = 0; i < V; i++) {
                System.out.println(
                        "Vertex " + i + ": " +
                                (dist[i] == Integer.MAX_VALUE ? "Unreachable" : dist[i])
                );
            }
        }
    }
}