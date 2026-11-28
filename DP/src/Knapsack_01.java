/**
 0/1 Knapsack Problem
 Find the maximum value that can be obtained without exceeding the given capacity of the knapsack.

 Approach: DP
 - Time Complexity: O(n * W)
 - Space Complexity: O(W)
 **/

public class Knapsack_01 {

    public static int knapsack(int[] wt, int[] val, int W) {

        int n = wt.length;
        int[] dp = new int[W + 1];

        for (int i = 0; i < n; i++) {
            for (int w = W; w >= wt[i]; w--) {

                dp[w] = Math.max(dp[w], val[i] + dp[w - wt[i]]);
            }
        }

        return dp[W];
    }

    public static void main(String[] args) {

        int[] wt = {1, 3, 4, 5};
        int[] val = {1, 4, 5, 7};
        int W = 7;

        System.out.println("Maximum Value: " + knapsack(wt, val, W));
    }
}
