/**
 Given an undirected graph, determine whether it is bipartite.
 A graph is bipartite if its vertices can be divided into two sets such that
 no two adjacent vertices belong to the same set.

 Approach: BFS + Graph Coloring
 - Time Complexity: O(V + E)
 - Space Complexity: O(V)
 **/

import java.util.*;

public class Bipartite_Graph {

    public static boolean isBipartite(int V, ArrayList<ArrayList<Integer>> adj) {
        int[] color = new int[V];
        Arrays.fill(color, -1);

        Queue<Integer> queue = new LinkedList<>();

        for (int start = 0; start < V; start++) {
            if (color[start] != -1) {
                continue;
            }

            color[start] = 0;
            queue.offer(start);

            while (!queue.isEmpty()) {
                int node = queue.poll();

                for (int neighbor : adj.get(node)) {
                    if (color[neighbor] == -1) {
                        color[neighbor] = 1 - color[node];
                        queue.offer(neighbor);
                    } else if (color[neighbor] == color[node]) {
                        return false;
                    }
                }
            }
        }

        return true;
    }

    public static void main(String[] args) {
        int V = 4;

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }

        adj.get(0).add(1);
        adj.get(1).add(0);

        adj.get(1).add(2);
        adj.get(2).add(1);

        adj.get(2).add(3);
        adj.get(3).add(2);

        adj.get(3).add(0);
        adj.get(0).add(3);

        boolean ans = isBipartite(V, adj);

        System.out.println("Graph is Bipartite: " + ans);
    }
}
