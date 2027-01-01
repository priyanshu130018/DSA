/**
 Largest Number: Arrange the given numbers to form the largest possible number.

 Approach: Priority Queue (Heap)
 - Time Complexity: O(n log n * d)
 - Space Complexity: O(n * d)

 Approach: Array Sorting + Custom Comparator
 - Time Complexity: O(n log n * d)
 - Space Complexity: O(n * d)

 Where
 d = maximum number of digits in an element
 */

import java.util.Arrays;
import java.util.PriorityQueue;

public class LargestNumber {

    public static String largestNumber(int[] arr) {

        // Approach: Priority Queue (Heap)

        PriorityQueue<String> pq = new PriorityQueue<>(
                (a, b) -> (b + a).compareTo(a + b)
        );

        for (int num : arr) {
            pq.offer(String.valueOf(num));
        }

        // Handle all zeros
        if (pq.peek().equals("0")) {
            return "0";
        }

        StringBuilder str = new StringBuilder();

        while (!pq.isEmpty()) {
            str.append(pq.poll());
        }

        return str.toString();



        /*
        // Approach: Array Sorting

        String[] nums = new String[arr.length];

        // Convert integers to strings
        for (int i = 0; i < arr.length; i++) {
            nums[i] = String.valueOf(arr[i]);
        }

        // Sort using custom comparator
        Arrays.sort(nums, (a, b) -> (b + a).compareTo(a + b));

        // Handle all zeros
        if (nums[0].equals("0")) {
            return "0";
        }

        StringBuilder str = new StringBuilder();

        for (String s : nums) {
            str.append(s);
        }

        return str.toString();

         */
    }

    public static void main(String[] args) {

        int[] arr = {3, 30, 34, 5, 9};
        System.out.println("Array: " + Arrays.toString(arr));

        String res = largestNumber(arr);
        System.out.println("Largest Number: " + res);
    }
}