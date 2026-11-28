/**
 Find a continuous subarray whose sum is equal to the target
 Return an empty list if no such subarray exists

 - Approach: Sliding Window (If all elements are non-negative)
   - Time Complexity: O(n)
   - Space Complexity: O(n)

 - Approach: Prefix Sum + HashMap
   - Time Complexity: O(n)
   - Space Complexity: O(n)
 **/

import java.util.*;

public class Subarray_Sum_k {

    public static List<Integer> findSubarray(int[] arr, int target) {
        // Approach: Sliding Window (If all elements are non-negative)

        List<Integer> subArr = new ArrayList<>();
        int curSum = 0, start = 0;

        for(int i = 0; i < arr.length; i++){
            curSum += arr[i];

            // shrink window if target exceeds
            while (curSum > target && start <= i) {
                curSum -= arr[start];
                start++;
            }

            if(curSum == target){
                for(int j = start; j <= i; j++){
                    subArr.add(arr[j]);
                }
                return subArr;
            }
        }
        return subArr;


        /*
        // Approach: Prefix Sum + HashMap

        Map<Integer, Integer> map = new HashMap<>();
        List<Integer> subArr = new ArrayList<>();

        int prefixSum = 0;
        map.put(0, -1);

        for (int i = 0; i < arr.length; i++) {
            prefixSum += arr[i];

            if (map.containsKey(prefixSum - target)) {
                int start = map.get(prefixSum - target) + 1;

                for (int j = start; j <= i; j++) {
                    subArr.add(arr[j]);
                }
                return subArr;
            }
            map.put(prefixSum, i);
        }
        return subArr;
        */
    }


    public static void main(String[] args) {

        int[] arr = {1, 2, 7, 5, 12};
        int target = 15;

        System.out.println("Array : " + Arrays.toString(arr));
        System.out.println("target: " + target);

        List<Integer> res = findSubarray(arr, target);
        System.out.println("Subarray with given target: " + Arrays.toString(res.toArray()));
    }
}


