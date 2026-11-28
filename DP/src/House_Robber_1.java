/**
 Given an array of house values,
 Find the maximum money you can rob without robbing two adjacent houses.

 Approach: Space Optimized DP
 - Time Complexity: O(n)
 - Space Complexity: O(1)

 Approach: Recursion + Memoization (Top Down DP)
 - Time Complexity: O(n)
 - Space Complexity: O(n)

 Approach: Tabulation (Bottom Up DP)
 - Time Complexity: O(n)
 - Space Complexity: O(n)
 **/

import java.util.Arrays;

public class House_Robber_1 {

    // Approach: Space Optimized DP
    public static int robOptimized(int[] nums) {

        int prev2 = 0;
        int prev1 = 0;

        for (int num : nums) {
            int curr = Math.max(prev1, prev2 + num);
            prev2 = prev1;
            prev1 = curr;
        }

        return prev1;
    }



    // Approach: Recursion + Memoization(Top Down DP)
    public static int findRob(int[] nums, int index, int[] dp) {

        if (index >= nums.length) return 0;

        if (dp[index] != -1) {
            return dp[index];
        }

        int rob = nums[index] + findRob(nums, index + 2, dp);
        int skip = findRob(nums, index + 1, dp);

        return dp[index] = Math.max(rob, skip);
    }



    // Approach: Bottom Up DP (Tabulation)
    public static int robTabulation(int[] nums) {

        int n = nums.length;

        if (n == 0) return 0;

        int[] dp = new int[n + 1];

        for (int i = n - 1; i >= 0; i--) {
            int rob = nums[i] + (i + 2 <= n ? dp[i + 2] : 0);
            int skip = dp[i + 1];

            dp[i] = Math.max(rob, skip);
        }

        return dp[0];



        /*
        int n = nums.length;

        if (n == 0) return 0;
        if (n == 1) return nums[0];

        int[] dp = new int[n];

        dp[0] = nums[0];
        dp[1] = Math.max(nums[0], nums[1]);

        for (int i = 2; i < n; i++) {
            dp[i] = Math.max(dp[i - 1], nums[i] + dp[i - 2]);
        }

        return dp[n - 1];

        */
    }



    public static void main(String[] args) {

        int[] nums = {2, 7, 9, 3, 1};

        int[] dp = new int[nums.length];
        Arrays.fill(dp, -1);

        System.out.println("House Values: " + java.util.Arrays.toString(nums));

        System.out.println("Maximum money Robbed:-");
        System.out.println("Space Optimized DP: " + robOptimized(nums));
        System.out.println("Top Down DP: " + findRob(nums, 0, dp));
        System.out.println("Bottom Up DP: " + robTabulation(nums));
    }
}
