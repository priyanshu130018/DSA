/**
 Given an array heights where heights[i] represents the height of the ith stone,
 Find the minimum energy required to reach the last stone. You can jump either 1 or 2 steps.
 The energy cost of a jump from i to j is |heights[i] - heights[j]|.

 Approach: Bottom-Up DP (Tabulation) with space optimization.
 - Time Complexity: O(n)
 - Space Complexity: O(1)
 **/

public class Frog_Jump {

    public static int frogJump(int[] heights) {
        int n = heights.length;

        if (n <= 1) {
            return 0;
        }

        int prev2 = 0;
        int prev1 = 0;

        for (int i = 1; i < n; i++) {
            int oneStep = prev1 + Math.abs(heights[i] - heights[i - 1]);

            int twoStep = Integer.MAX_VALUE;
            if (i > 1) {
                twoStep = prev2 + Math.abs(heights[i] - heights[i - 2]);
            }

            int curr = Math.min(oneStep, twoStep);

            prev2 = prev1;
            prev1 = curr;
        }

        return prev1;
    }

    public static void main(String[] args) {

        int[] heights = {10, 20, 30, 10};
        System.out.println("Heights Array: " + java.util.Arrays.toString(heights));

        int ans = frogJump(heights);
        System.out.println("Minimum Energy Required: " + ans);
    }
}