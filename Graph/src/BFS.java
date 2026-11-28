/**
 Given a graph, traverse all reachable vertices starting from a source vertex.
 Visit vertices level by level.

 Approach: BFS + Queue + array of ArrayLists.

 - Time Complexity: O(V + E)
 - Space Complexity: O(V)
 **/

import java.util.*;

public class BFS {

    public static void bfs(int V, ArrayList<Integer>[] graph, int start) {

        boolean[] visited = new boolean[V];
        Queue<Integer> queue = new LinkedList<>();

        visited[start] = true;
        queue.add(start);

        while (!queue.isEmpty()) {
            int node = queue.poll();
            System.out.print(node + " ");

            for (int neighbor : graph[node]) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.add(neighbor);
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

        graph[0].add(1);
        graph[0].add(2);
        graph[1].add(3);
        graph[1].add(4);
        graph[2].add(4);

        System.out.println("BFS Traversal:");
        bfs(V, graph, 0);
    }
}