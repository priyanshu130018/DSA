/**
 Given a connected, weighted, undirected graph, find its Minimum Spanning
 Tree (MST) using Kruskal's Algorithm.

 Approach: Sort + Disjoint Set Union (DSU)

 - Time Complexity: O(E log E)
 - Space Complexity: O(V + E)
 **/

import java.util.*;

public class Kruskal_Algorithm {

    static class Edge {
        int src;
        int dest;
        int weight;

        Edge(int src, int dest, int weight) {
            this.src = src;
            this.dest = dest;
            this.weight = weight;
        }
    }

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

    public static void kruskal(int V, Edge[] edges) {

        Arrays.sort(edges, Comparator.comparingInt(edge -> edge.weight));

        DSU dsu = new DSU(V);

        int mstWeight = 0;
        int edgesUsed = 0;

        System.out.println("Edges in Minimum Spanning Tree:");

        for (Edge edge : edges) {
            if (dsu.union(edge.src, edge.dest)) {
                System.out.println(
                        edge.src + " - " + edge.dest + " : " + edge.weight
                );

                mstWeight += edge.weight;
                edgesUsed++;

                if (edgesUsed == V - 1) {
                    break;
                }
            }
        }

        if (edgesUsed != V - 1) {
            System.out.println("Graph is disconnected. No spanning tree exists.");
        } else {
            System.out.println("Total MST Weight: " + mstWeight);
        }
    }

    public static void main(String[] args) {

        int V = 4;

        Edge[] edges = {
                new Edge(0, 1, 10),
                new Edge(0, 2, 6),
                new Edge(0, 3, 5),
                new Edge(1, 3, 15),
                new Edge(2, 3, 4)
        };

        kruskal(V, edges);
    }
}