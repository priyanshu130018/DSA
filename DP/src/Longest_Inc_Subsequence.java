/**
 Find the length of the longest strictly increasing subsequence from the given array.
 Subsequence: A sequence formed by selecting elements from an array while maintaining their original order.
              Elements do NOT need to be next to each other.

 Approach: Binary Search
 - Time Complexity: O(n log n)
 - Space Complexity: O(n)
 */

import java.util.Arrays;

public class Longest_Inc_Subsequence {

    public static int lengthOfLIS(int[] arr) {

        if (arr == null || arr.length == 0) return 0;

        int[] newArr = new int[arr.length];
        int size = 0;

        for (int val : arr) {
            int left = 0;
            int right = size;

            while (left < right) {
                int mid = left + (right - left) / 2;

                if (newArr[mid] < val) {
                    left = mid + 1;
                } else {
                    right = mid;
                }
            }

            newArr[left] = val;

            if (left == size) {
                size++;
            }
        }

        return size;
    }

    public static void main(String[] args) {

        int[] nums = {10, 9, 2, 5, 3, 7, 10, 18};
        System.out.println("Given arrays: " + Arrays.toString(nums));

        System.out.println("Length of Longest Increasing Subsequence: " + lengthOfLIS(nums));
    }
}