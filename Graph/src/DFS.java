/**
 Given a graph, traverse all reachable vertices from a source vertex.

 Approach: Recursive DFS + array of ArrayLists
 - Time Complexity: O(V + E)
 - Space Complexity: O(V)

 Approach: DFS + Stack + array of ArrayLists
 - Time Complexity: O(V + E)
 - Space Complexity: O(V)
 **/

import java.util.*;

public class DFS {

    // Approach: Recursive DFS
    public static void dfsRecursive(int node, ArrayList<Integer>[] graph, boolean[] visited) {

        visited[node] = true;
        System.out.print(node + " ");

        for (int neighbor : graph[node]) {
            if (!visited[neighbor]) {
                dfsRecursive(neighbor, graph, visited);
            }
        }
    }

    // Approach: Iterative DFS using Stack
    public static void dfsStack(int V, ArrayList<Integer>[] graph, int start) {

        boolean[] visited = new boolean[V];
        Stack<Integer> stack = new Stack<>();

        stack.push(start);

        while (!stack.isEmpty()) {
            int node = stack.pop();

            if (!visited[node]) {
                visited[node] = true;
                System.out.print(node + " ");

                for (int neighbor : graph[node]) {
                    if (!visited[neighbor]) {
                        stack.push(neighbor);
                    }
                }
            }
        }
    }


    public static void main(String[] args) {
        int V = 5;

        ArrayList<Integer>[] graph = new ArrayList[V];

        for (int i = 0; i < V; i++) {
            graph[i] = new ArrayList<>();
        }

        // Add edges
        graph[0].add(1);
        graph[0].add(2);
        graph[1].add(3);
        graph[1].add(4);
        graph[2].add(4);

        System.out.println("Recursive DFS:");
        boolean[] visited = new boolean[V];
        dfsRecursive(0, graph, visited);

        System.out.println("\nStack-based DFS:");
        dfsStack(V, graph, 0);
    }
}