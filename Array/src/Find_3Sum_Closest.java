/**
 Find any three integers at distinct indices in array such that the sum is closest to target.
 Return the sum of the three integers

 Approach: Sorting + Two-Pointer
 - Time Complexity: O(n²)
 - Space Complexity: O(1)
 */

import java.util.*;

public class Find_3Sum_Closest {

    public static int findClosest(int[] arr, int target) {

        Arrays.sort(arr);

        // Initialize with the sum of any three valid elements
        int closestSum = arr[0] + arr[1] + arr[2];

        for (int i = 0; i < arr.length - 2; i++) {

            int left = i + 1;
            int right = arr.length - 1;

            while (left < right) {

                int sum = arr[i] + arr[left] + arr[right];

                // Check whether current sum is closer to target
                if (Math.abs(sum - target) < Math.abs(closestSum - target)) {
                    closestSum = sum;
                }

                if (sum == target) {
                    return sum;
                }
                else if (sum < target) {
                    left++;
                }
                else right--;
            }
        }

        return closestSum;
    }


    public static void main(String[] args) {

        int[] arr = {-1, 2, 1, -4};
        int target = 1;

        System.out.println("Array: " + Arrays.toString(arr));
        System.out.println("Target: " + target);

        int res = findClosest(arr, target);
        System.out.println("Closest Sum: " + res);
    }

}
