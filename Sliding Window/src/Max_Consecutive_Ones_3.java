/**
 Find the maximum number of consecutive 1s, if you can flip at most k zeros

 Approach: Sliding Window
 - Time Complexity: O(n)
 - Space Complexity: O(1)
 **/

import java.util.Arrays;

public class Max_Consecutive_Ones_3 {

    public static int longestOnes(int[] arr, int k) {
        // Approach: Sliding Window

        int j = 0;
        int zeros = 0;
        int maxLen = 0;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] == 0) {
                zeros++;
            }

            // remove zeros if more than k
            while (zeros > k) {
                if (arr[j] == 0) {
                    zeros--;
                }
                j++;
            }

            maxLen = Math.max(maxLen, i - j + 1);
        }

        return maxLen;
    }

    public static void main(String[] args) {

        int[] arr = {1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0};
        int k = 3;
        System.out.println("Array : " + Arrays.toString(arr));

        System.out.println("Max Consecutive 1s : " + longestOnes(arr, k));
    }
}
