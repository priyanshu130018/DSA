/**
 Given an array of positive integers and a target sum, determine whether
 there exists a subset whose elements add up to the target.

 Approach: Bottom-Up DP
 - Time Complexity: O(n * m)
 - Space Complexity: O(m)
 where m = target
 **/

import java.util.Arrays;

public class Subset_Sum {

    public static boolean isSubsetSum(int[] nums, int target) {
        boolean[] dp = new boolean[target + 1];

        dp[0] = true;

        for (int num : nums) {
            for (int i = target; i >= num; i--) {
                dp[i] = dp[i] || dp[i - num];
            }
        }

        return dp[target];
    }

    public static void main(String[] args) {

        int[] nums = {3, 34, 4, 12, 5, 2};
        int target = 9;
        System.out.println("Array: " + Arrays.toString(nums));
        System.out.println("Target Sum: " + target);

        boolean ans = isSubsetSum(nums, target);
        System.out.println("Subset with Target Sum Exists: " + ans);
    }
}