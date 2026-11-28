/**
 Given an undirected graph, detect whether it contains a cycle.

 Approach: DFS + visited array and parent tracking

 - Time Complexity: O(V + E)
 - Space Complexity: O(V)
 **/

import java.util.*;

public class Detect_Cycle_In_Undirected_Graph {

    public static boolean isCyclic(int V, ArrayList<ArrayList<Integer>> adj) {
        boolean[] visited = new boolean[V];

        for (int i = 0; i < V; i++) {
            if (!visited[i] && dfs(i, -1, adj, visited)) {
                return true;
            }
        }
        return false;
    }

    private static boolean dfs(int node, int parent, ArrayList<ArrayList<Integer>> adj, boolean[] visited) {
        visited[node] = true;

        for (int neighbor : adj.get(node)) {
            if (!visited[neighbor]) {
                if (dfs(neighbor, node, adj, visited)) {
                    return true;
                }
            } else if (neighbor != parent) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int V = 5;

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

        adj.get(3).add(1);
        adj.get(1).add(3);

        adj.get(3).add(4);
        adj.get(4).add(3);

        boolean ans = isCyclic(V, adj);

        System.out.println("Graph Contains Cycle: " + ans);
    }
}
