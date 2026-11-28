/**
 Given a weighted graph, find the shortest distances between every pair
 of vertices using the Floyd-Warshall Algorithm.

 Approach: Bottom-Up DP

 - Time Complexity: O(V^3)
 - Space Complexity: O(V^2)
 **/

import java.util.Arrays;

public class Floyd_Warshall {

    private static final int INF = 1_000_000_000;

    public static void floydWarshall(int[][] dist) {

        int V = dist.length;

        for (int k = 0; k < V; k++) {
            for (int i = 0; i < V; i++) {
                for (int j = 0; j < V; j++) {

                    if (dist[i][k] != INF && dist[k][j] != INF) {
                        dist[i][j] = Math.min(
                                dist[i][j],
                                dist[i][k] + dist[k][j]
                        );
                    }
                }
            }
        }
    }

    public static void main(String[] args) {

        int[][] dist = {
                {0,   5,   INF, 10},
                {INF, 0,   3,   INF},
                {INF, INF, 0,   1},
                {INF, INF, INF, 0}
        };

        floydWarshall(dist);

        System.out.println("Shortest Distance Matrix:");

        for (int[] row : dist) {
            for (int value : row) {
                System.out.print(
                        (value == INF ? "INF" : value) + "\t"
                );
            }
            System.out.println();
        }
    }
}