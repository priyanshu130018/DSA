/**
 Given a connected, weighted, undirected graph, find its Minimum Spanning
 Tree (MST) using Prim's Algorithm.

 Approach: Greedily select the minimum-weight edge connecting the MST to an unvisited vertex using a PriorityQueue.

 - Time Complexity: O((V + E) log V)
 - Space Complexity: O(V + E)
 **/

import java.util.*;

public class Prim_Algorithm {

    public static int primMST(int V, List<List<int[]>> adj) {

        boolean[] visited = new boolean[V];

        PriorityQueue<int[]> pq = new PriorityQueue<>(
                (a, b) -> Integer.compare(a[0], b[0])
        );

        pq.offer(new int[]{0, 0}); // {weight, vertex}

        int mstWeight = 0;
        int edgesUsed = 0;

        while (!pq.isEmpty() && edgesUsed < V) {

            int[] current = pq.poll();
            int weight = current[0];
            int node = current[1];

            if (visited[node]) {
                continue;
            }

            visited[node] = true;
            mstWeight += weight;
            edgesUsed++;

            for (int[] edge : adj.get(node)) {
                int neighbor = edge[0];
                int edgeWeight = edge[1];

                if (!visited[neighbor]) {
                    pq.offer(new int[]{edgeWeight, neighbor});
                }
            }
        }

        if (edgesUsed != V) {
            System.out.println("Graph is disconnected. No spanning tree exists.");
            return -1;
        }

        return mstWeight;
    }

    public static void main(String[] args) {

        int V = 5;

        List<List<int[]>> adj = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }

        // Undirected weighted graph
        adj.get(0).add(new int[]{1, 2});
        adj.get(1).add(new int[]{0, 2});

        adj.get(0).add(new int[]{3, 6});
        adj.get(3).add(new int[]{0, 6});

        adj.get(1).add(new int[]{2, 3});
        adj.get(2).add(new int[]{1, 3});

        adj.get(1).add(new int[]{3, 8});
        adj.get(3).add(new int[]{1, 8});

        adj.get(1).add(new int[]{4, 5});
        adj.get(4).add(new int[]{1, 5});

        adj.get(2).add(new int[]{4, 7});
        adj.get(4).add(new int[]{2, 7});

        int mstWeight = primMST(V, adj);

        if (mstWeight != -1) {
            System.out.println("Minimum Spanning Tree Weight: " + mstWeight);
        }
    }
}