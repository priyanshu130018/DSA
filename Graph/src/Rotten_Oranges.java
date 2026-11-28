/**
 Given an m x n grid where 0 represents an empty cell, 1 represents a fresh
 orange, and 2 represents a rotten orange, find the minimum time required
 for all fresh oranges to become rotten. Each minute, rotten oranges infect
 adjacent fresh oranges horizontally or vertically.

 Approach: Multi-source BFS + Queue

 - Time Complexity: O(m * n)
 - Space Complexity: O(m * n)
 **/

import java.util.*;

public class Rotten_Oranges {

    public static int orangesRotting(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        Queue<int[]> queue = new LinkedList<>();
        int fresh = 0;
        int minutes = 0;

        // Add all initially rotten oranges to the queue
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (grid[i][j] == 2) {
                    queue.offer(new int[]{i, j});
                } else if (grid[i][j] == 1) {
                    fresh++;
                }
            }
        }

        if (fresh == 0) {
            return 0;
        }

        int[][] directions = {
                {-1, 0},
                {1, 0},
                {0, -1},
                {0, 1}
        };

        while (!queue.isEmpty()) {

            int size = queue.size();
            boolean rottedThisMinute = false;

            for (int i = 0; i < size; i++) {

                int[] current = queue.poll();
                int row = current[0];
                int col = current[1];

                for (int[] direction : directions) {

                    int newRow = row + direction[0];
                    int newCol = col + direction[1];

                    if (newRow >= 0 && newRow < m
                            && newCol >= 0 && newCol < n
                            && grid[newRow][newCol] == 1) {

                        grid[newRow][newCol] = 2;
                        fresh--;

                        queue.offer(new int[]{newRow, newCol});
                        rottedThisMinute = true;
                    }
                }
            }

            if (rottedThisMinute) {
                minutes++;
            }
        }

        return fresh == 0 ? minutes : -1;
    }

    public static void main(String[] args) {

        int[][] grid = {
                {2, 1, 1},
                {1, 1, 0},
                {0, 1, 1}
        };

        System.out.println("Minimum Time to Rot All Oranges: "
                + orangesRotting(grid));
    }
}