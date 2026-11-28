/**
 Given an undirected graph represented by an adjacency matrix, count the
 number of connected components (provinces).

 Approach: DFS + count
 - Time Complexity: O(V^2)
 - Space Complexity: O(V)
 **/

public class Number_Of_Provinces {

    public static int findCircleNum(int[][] isConnected) {

        int V = isConnected.length;
        boolean[] visited = new boolean[V];
        int provinces = 0;

        for (int i = 0; i < V; i++) {

            if (!visited[i]) {
                dfs(i, isConnected, visited);
                provinces++;
            }
        }

        return provinces;
    }

    private static void dfs(
            int node, int[][] isConnected, boolean[] visited) {

        visited[node] = true;

        for (int neighbor = 0; neighbor < isConnected.length; neighbor++) {

            if (isConnected[node][neighbor] == 1 && !visited[neighbor]) {
                dfs(neighbor, isConnected, visited);
            }
        }
    }

    public static void main(String[] args) {

        int[][] isConnected = {
                {1, 1, 0},
                {1, 1, 0},
                {0, 0, 1}
        };

        System.out.println("Number of Provinces: " + findCircleNum(isConnected));
    }
}