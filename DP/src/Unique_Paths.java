/**
 Given an m x n grid, find the number of unique paths from the top-left cell
 to the bottom-right cell. You can only move right or down.

 Approach: Bottom-Up DP (Tabulation) with Space Optimization.
 - Time Complexity: O(m * n)
 - Space Complexity: O(n)
 **/

public class Unique_Paths {

    public static int uniquePaths(int m, int n) {
        int[] dp = new int[n];

        // Base case: one way to reach the starting cell
        dp[0] = 1;

        for (int i = 0; i < m; i++) {
            for (int j = 1; j < n; j++) {
                dp[j] = dp[j] + dp[j - 1];
            }
        }

        return dp[n - 1];
    }

    public static void main(String[] args) {

        int m = 3;
        int n = 7;
        System.out.println("Grid Size: " + m + " x " + n);

        int ans = uniquePaths(m, n);
        System.out.println("Number of Unique Paths: " + ans);
    }
}