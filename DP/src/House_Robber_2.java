/**
 Given a circular array of house values,
 Find the maximum money you can rob without robbing two adjacent houses
 first and last are also adjacent

 Approach: Space Optimized DP
 - Time Complexity: O(n)
 - Space Complexity: O(1)
**/

import java.util.Arrays;

public class House_Robber_2 {

    //  Approach: Space Optimized DP
    public static int robOptimized(int[] nums) {

        int n = nums.length;

        if (n == 0) return 0;
        if (n == 1) return nums[0];

        return Math.max(
                robRangeOptimized(nums, 0, n - 2),
                robRangeOptimized(nums, 1, n - 1)
        );
    }

    public static int robRangeOptimized(int[] nums, int start, int end) {

        int prev1 = 0;
        int prev2 = 0;

        for (int i = start; i <= end; i++) {
            int current = Math.max(nums[i] + prev2, prev1);
            prev2 = prev1;
            prev1 = current;
        }

        return prev1;
    }


    public static void main(String[] args) {

        int[] nums = {2, 3, 2};

        System.out.println("House Values: " + Arrays.toString(nums));

        System.out.println("Maximum money Robbed: " + robOptimized(nums));
    }
}
