/**
 Given a weighted graph, find the shortest distance from a source vertex
 to every other vertex using Dijkstra's Algorithm.

 Approach: Greedy algorithm + PriorityQueue (Min-Heap)
 - Time Complexity: O((V + E) log V)
 - Space Complexity: O(V + E)
 **/

import java.util.*;

public class Dijkstra_Algorithm {

    public static int[] dijkstra(int V, List<List<int[]>> adj, int source) {

        int[] dist = new int[V];
        Arrays.fill(dist, Integer.MAX_VALUE);

        PriorityQueue<int[]> pq = new PriorityQueue<>(
                (a, b) -> Integer.compare(a[1], b[1])
        );

        dist[source] = 0;
        pq.offer(new int[]{source, 0});

        while (!pq.isEmpty()) {

            int[] current = pq.poll();
            int node = current[0];
            int distance = current[1];

            if (distance > dist[node]) {
                continue;
            }

            for (int[] edge : adj.get(node)) {

                int neighbor = edge[0];
                int weight = edge[1];

                if (dist[node] != Integer.MAX_VALUE
                        && dist[node] + weight < dist[neighbor]) {

                    dist[neighbor] = dist[node] + weight;
                    pq.offer(new int[]{neighbor, dist[neighbor]});
                }
            }
        }

        return dist;
    }

    public static void main(String[] args) {

        int V = 5;

        List<List<int[]>> adj = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }

        // Undirected weighted graph
        adj.get(0).add(new int[]{1, 4});
        adj.get(0).add(new int[]{2, 1});

        adj.get(1).add(new int[]{0, 4});
        adj.get(1).add(new int[]{2, 2});
        adj.get(1).add(new int[]{3, 5});

        adj.get(2).add(new int[]{0, 1});
        adj.get(2).add(new int[]{1, 2});
        adj.get(2).add(new int[]{3, 8});
        adj.get(2).add(new int[]{4, 10});

        adj.get(3).add(new int[]{1, 5});
        adj.get(3).add(new int[]{2, 8});
        adj.get(3).add(new int[]{4, 2});

        adj.get(4).add(new int[]{2, 10});
        adj.get(4).add(new int[]{3, 2});

        int source = 0;

        int[] distances = dijkstra(V, adj, source);

        System.out.println("Shortest distances from source " + source + ":");

        for (int i = 0; i < V; i++) {
            System.out.println("Vertex " + i + ": " +
                    (distances[i] == Integer.MAX_VALUE ? "Unreachable" : distances[i]));
        }
    }
}