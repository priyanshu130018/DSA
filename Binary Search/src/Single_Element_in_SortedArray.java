/**
 Every element appears exactly twice except one element, which appears once.
 Find that single element in a sorted array

 Approach: Binary Search
 - Time Complexity: O(log n)
 - Space Complexity: O(1)
 */

import java.util.Arrays;

public class Single_Element_in_SortedArray {

    public static int singleEle(int[] arr) {

        if(arr.length % 2 == 0) return -1;

        int left = 0;
        int right = arr.length - 1;

        while (left < right) {

            int mid = left + (right - left) / 2;

            if(mid % 2 != 0) {
                mid--;
            }

            if(arr[mid] == arr[mid+1]) {
                left = mid + 2;
            } else {
                right = mid;
            }
        }

        return arr[left];
    }

    public static void main(String[] args) {

        int[] arr = {1, 1, 2, 3, 3, 4, 4};
        System.out.println("Array: " + Arrays.toString(arr));

        int result = singleEle(arr);
        System.out.println("Single Element in sorted array: " + result);
    }
}
