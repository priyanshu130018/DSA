/**
 Given a directed acyclic graph (DAG), return a linear ordering of its
 vertices such that every directed edge u -> v places u before v.

 Approach: DFS + stack

 - Time Complexity: O(V + E)
 - Space Complexity: O(V)
 **/

import java.util.*;

public class Topological_Sort {

    public static List<Integer> topologicalSort(
            int V, List<List<Integer>> adj) {

        boolean[] visited = new boolean[V];
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < V; i++) {
            if (!visited[i]) {
                dfs(i, adj, visited, stack);
            }
        }

        List<Integer> result = new ArrayList<>();

        while (!stack.isEmpty()) {
            result.add(stack.pop());
        }

        return result;
    }

    private static void dfs(
            int node, List<List<Integer>> adj,
            boolean[] visited, Stack<Integer> stack) {

        visited[node] = true;

        for (int neighbor : adj.get(node)) {
            if (!visited[neighbor]) {
                dfs(neighbor, adj, visited, stack);
            }
        }

        stack.push(node);
    }

    public static void main(String[] args) {

        int V = 6;

        List<List<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }

        // Directed acyclic graph
        adj.get(5).add(2);
        adj.get(5).add(0);
        adj.get(4).add(0);
        adj.get(4).add(1);
        adj.get(2).add(3);
        adj.get(3).add(1);

        List<Integer> result = topologicalSort(V, adj);

        System.out.println("Topological Sort: " + result);
    }
}