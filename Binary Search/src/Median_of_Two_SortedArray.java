/**
 Find the median of two sorted arrays.

 Approach: Binary Search
 - Time Complexity: O(log(min(m, n)))
 - Space Complexity: O(1)
 where
 m = arr1.length
 n = arr2.length
 **/

public class Median_of_Two_SortedArray {

    public static double findMedianSortedArrays(int[] arr1, int[] arr2) {

        if (arr1.length > arr2.length) {
            return findMedianSortedArrays(arr2, arr1);
        }

        int m = arr1.length;
        int n = arr2.length;

        int low = 0;
        int high = m;

        while (low <= high) {

            int mid1 = low + (high - low) / 2;
            int mid2 = (m + n + 1) / 2 - mid1;

            int left1 = (mid1 == 0) ? Integer.MIN_VALUE : arr1[mid1 - 1];
            int right1 = (mid1 == m) ? Integer.MAX_VALUE : arr1[mid1];

            int left2 = (mid2 == 0) ? Integer.MIN_VALUE : arr2[mid2 - 1];
            int right2 = (mid2 == n) ? Integer.MAX_VALUE : arr2[mid2];

            // Correct partition
            if (left1 <= right2 && left2 <= right1) {

                // Total length is even
                if ((m + n) % 2 == 0) {
                    return (Math.max(left1, left2)
                            + Math.min(right1, right2)) / 2.0;
                }

                // Total length is odd
                return Math.max(left1, left2);
            }

            // Move partition left
            else if (left1 > right2) {
                high = mid1 - 1;
            }

            // Move partition right
            else {
                low = mid1 + 1;
            }
        }

        return 0.0;
    }

    public static void main(String[] args) {

        int[] nums1 = {1,2,3,4};
        int[] nums2 = {10,11,12,13,14,15};

        double result = findMedianSortedArrays(nums1, nums2);

        System.out.println("Median = " + result);
    }
}
