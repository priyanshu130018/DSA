/**
 Given a directed graph, find all Strongly Connected Components (SCCs).
 An SCC is a maximal set of vertices where every vertex can reach every other.

 Approach: Kosaraju's Algorithm + DFS + graph reversal

 - Time Complexity: O(V + E)
 - Space Complexity: O(V + E)
 **/

import java.util.*;

public class Strongly_Connected_Components {

    private static void dfs(int node, List<List<Integer>> adj,
                            boolean[] visited, Stack<Integer> stack) {

        visited[node] = true;

        for (int neighbor : adj.get(node)) {
            if (!visited[neighbor]) {
                dfs(neighbor, adj, visited, stack);
            }
        }

        stack.push(node);
    }

    private static void dfsReverse(int node, List<List<Integer>> reverse,
                                   boolean[] visited, List<Integer> component) {

        visited[node] = true;
        component.add(node);

        for (int neighbor : reverse.get(node)) {
            if (!visited[neighbor]) {
                dfsReverse(neighbor, reverse, visited, component);
            }
        }
    }

    public static List<List<Integer>> kosaraju(
            int V, List<List<Integer>> adj) {

        boolean[] visited = new boolean[V];
        Stack<Integer> stack = new Stack<>();

        // Step 1: Store vertices in finishing order
        for (int i = 0; i < V; i++) {
            if (!visited[i]) {
                dfs(i, adj, visited, stack);
            }
        }

        // Step 2: Reverse all graph edges
        List<List<Integer>> reverse = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            reverse.add(new ArrayList<>());
        }

        for (int u = 0; u < V; u++) {
            for (int v : adj.get(u)) {
                reverse.get(v).add(u);
            }
        }

        // Step 3: DFS in reverse finishing order
        Arrays.fill(visited, false);
        List<List<Integer>> components = new ArrayList<>();

        while (!stack.isEmpty()) {
            int node = stack.pop();

            if (!visited[node]) {
                List<Integer> component = new ArrayList<>();
                dfsReverse(node, reverse, visited, component);
                components.add(component);
            }
        }

        return components;
    }

    public static void main(String[] args) {

        int V = 5;

        List<List<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }

        adj.get(0).add(2);
        adj.get(2).add(1);
        adj.get(1).add(0);
        adj.get(0).add(3);
        adj.get(3).add(4);

        List<List<Integer>> result = kosaraju(V, adj);

        System.out.println("Strongly Connected Components:");

        for (List<Integer> component : result) {
            System.out.println(component);
        }
    }
}