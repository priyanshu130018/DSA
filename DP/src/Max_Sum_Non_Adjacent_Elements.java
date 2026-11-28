/**
 Given an array of integers, find the maximum sum of elements such that no two
 selected elements are adjacent. You may choose no elements if the array is empty.

 Approach: Bottom-Up DP
 - Time Complexity: O(n)
 - Space Complexity: O(1)
 **/

public class Max_Sum_Non_Adjacent_Elements {

    public static int maxSum(int[] nums) {
        int prev2 = 0;
        int prev1 = 0;

        for (int num : nums) {
            int take = num + prev2;
            int skip = prev1;

            int curr = Math.max(take, skip);

            prev2 = prev1;
            prev1 = curr;
        }

        return prev1;
    }

    public static void main(String[] args) {
        int[] nums = {2, 1, 4, 9};

        int ans = maxSum(nums);

        System.out.println("Array: " + java.util.Arrays.toString(nums));
        System.out.println("Maximum Sum of Non-Adjacent Elements: " + ans);
    }
}