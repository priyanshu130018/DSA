/**
 Given an array of positive integers nums, determine whether it can be partitioned
 into two subsets whose sums are equal.

 Approach: Bottom-Up DP
 - Time Complexity: O(n * target)
 - Space Complexity: O(target)
 **/

public class Partition_Equal_Subset_Sum {

    public static boolean canPartition(int[] nums) {
        int totalSum = 0;

        for (int num : nums) {
            totalSum += num;
        }

        if (totalSum % 2 != 0) {
            return false;
        }

        int target = totalSum / 2;
        boolean[] dp = new boolean[target + 1];

        // Base case: a subset with sum 0 is always possible
        dp[0] = true;

        for (int num : nums) {
            for (int sum = target; sum >= num; sum--) {
                dp[sum] = dp[sum] || dp[sum - num];
            }
        }

        return dp[target];
    }

    public static void main(String[] args) {

        int[] nums = {1, 5, 11, 5};
        System.out.println("Array: " + java.util.Arrays.toString(nums));

        boolean ans = canPartition(nums);
        System.out.println("Can Partition into Equal Subsets: " + ans);
    }
}