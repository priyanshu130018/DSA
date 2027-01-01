/**
 Find the k largest elements in a given array

 Approach: Priority Queue (Min Heap)
 - Time Complexity: O(n log k)
 - Space Complexity: O(k)
 */

import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

public class K_Largest_Elements {

    public static List<Integer> kLargest(int[] arr, int k) {

        // Approach: Min Heap

        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for (int num : arr) {
            pq.offer(num);

            if (pq.size() > k) {
                pq.poll();
            }
        }

        List<Integer> res = new ArrayList<>();

        while (!pq.isEmpty()) {
            res.add(pq.poll());
        }

        return res;
    }

    public static void main(String[] args) {

        int[] arr = {7, 10, 4, 3, 20, 15};
        int k = 3;

        System.out.println("Array: " + Arrays.toString(arr));

        List<Integer> res = kLargest(arr, k);
        System.out.println("K Largest Elements: " + res);
    }

}