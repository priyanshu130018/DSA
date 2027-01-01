/**
 Find the k smallest elements in a given array

 Approach: Priority Queue (Max Heap)
 - Time Complexity: O(n log k)
 - Space Complexity: O(k)
 */

import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Collections;

public class K_Smallest_Elements {

    public static List<Integer> kSmallest(int[] arr, int k) {

        // Approach: Max Heap

        PriorityQueue<Integer> pq = new PriorityQueue<>(
                Collections.reverseOrder()
        );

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

        List<Integer> res = kSmallest(arr, k);
        System.out.println("K Smallest Elements: " + res);
    }
}