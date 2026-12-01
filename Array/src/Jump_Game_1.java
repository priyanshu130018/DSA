/**
 Determine whether it is possible to reach the last index of the array.
 Each value of array represents the max number of positions you can jump forward

 Approach: Greedy
 - Time Complexity: O(n)
 - Space Complexity: O(1)
 **/

import java.util.*;

public class Jump_Game_1 {

    public static boolean canJump(int[] nums) {

        int maxReach = 0;

        for (int i = 0; i < nums.length; i++) {

            // If current index is not reachable
            if (i > maxReach) {
                return false;
            }

            maxReach = Math.max(maxReach, i + nums[i]);

            if (maxReach >= nums.length - 1) {
                return true;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        int[] nums = {2, 3, 1, 1, 4};
        System.out.println("Array: " + Arrays.toString(nums));

        boolean result = canJump(nums);
        System.out.println("Can Reach Last Index: " + result);
    }
}
