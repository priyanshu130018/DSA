/**
 Given a weighted, undirected graph, find the shortest path from a source
 vertex to a destination vertex.

 Approach: Dijkstra's Algorithm + PriorityQueue + parent array

 - Time Complexity: O((V + E) log V)
 - Space Complexity: O(V + E)
 **/

import java.util.*;

public class Shortest_Path {

    public static List<Integer> shortestPath(
            int V, List<List<int[]>> adj, int source, int destination) {

        int[] dist = new int[V];
        int[] parent = new int[V];

        Arrays.fill(dist, Integer.MAX_VALUE);

        for (int i = 0; i < V; i++) {
            parent[i] = i;
        }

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

                if ((long) dist[node] + weight < dist[neighbor]) {
                    dist[neighbor] = dist[node] + weight;
                    parent[neighbor] = node;
                    pq.offer(new int[]{neighbor, dist[neighbor]});
                }
            }
        }

        if (dist[destination] == Integer.MAX_VALUE) {
            return Collections.emptyList();
        }

        List<Integer> path = new ArrayList<>();
        int node = destination;

        while (parent[node] != node) {
            path.add(node);
            node = parent[node];
        }

        path.add(source);
        Collections.reverse(path);

        return path;
    }

    public static void main(String[] args) {

        int V = 5;

        List<List<int[]>> adj = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }

        // Undirected weighted graph
        addEdge(adj, 0, 1, 2);
        addEdge(adj, 0, 2, 4);
        addEdge(adj, 1, 2, 1);
        addEdge(adj, 1, 3, 7);
        addEdge(adj, 2, 4, 3);
        addEdge(adj, 3, 4, 1);

        int source = 0;
        int destination = 4;

        List<Integer> path = shortestPath(V, adj, source, destination);

        if (path.isEmpty()) {
            System.out.println("No path exists.");
        } else {
            System.out.println("Shortest Path: " + path);
        }
    }

    private static void addEdge(
            List<List<int[]>> adj, int u, int v, int weight) {

        adj.get(u).add(new int[]{v, weight});
        adj.get(v).add(new int[]{u, weight});
    }
}