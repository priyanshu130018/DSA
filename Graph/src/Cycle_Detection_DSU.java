/**
 Given an undirected graph, determine whether it contains a cycle.

 Approach: Disjoint Set Union (DSU) / Union-Find

 - Time Complexity: O(V + E * α(V))
 - Space Complexity: O(V)
 **/

public class Cycle_Detection_DSU {

    static class DSU {
        int[] parent;
        int[] rank;

        DSU(int V) {
            parent = new int[V];
            rank = new int[V];

            for (int i = 0; i < V; i++) {
                parent[i] = i;
            }
        }

        int find(int node) {
            if (parent[node] != node) {
                parent[node] = find(parent[node]);
            }

            return parent[node];
        }

        boolean union(int u, int v) {

            int rootU = find(u);
            int rootV = find(v);

            if (rootU == rootV) {
                return false;
            }

            if (rank[rootU] < rank[rootV]) {
                parent[rootU] = rootV;
            } else if (rank[rootU] > rank[rootV]) {
                parent[rootV] = rootU;
            } else {
                parent[rootV] = rootU;
                rank[rootU]++;
            }

            return true;
        }
    }

    public static boolean hasCycle(int V, int[][] edges) {

        DSU dsu = new DSU(V);

        for (int[] edge : edges) {

            int u = edge[0];
            int v = edge[1];

            if (!dsu.union(u, v)) {
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) {

        int V = 4;

        int[][] edges = {
                {0, 1},
                {1, 2},
                {2, 3},
                {3, 0}
        };

        System.out.println("Graph Contains Cycle: " + hasCycle(V, edges));
    }
}