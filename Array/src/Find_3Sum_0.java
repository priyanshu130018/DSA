/**
 Find any three numbers whose sum equals that sum to zero

 Approach: HashSet
 - Time Complexity: O(n²)
 - Space Complexity: O(n)

 Approach: Sorting + Two-Pointer
 - Time Complexity: O(n²)
 - Space Complexity: O(1)
 */

import java.lang.reflect.Array;
import java.util.*;

public class Find_3Sum_0 {

    public static List<List<Integer>> findTriplet(int[] arr) {

        //  Approach: HashSet

        Set<List<Integer>> result = new HashSet<>();

        for (int i = 0; i < arr.length-2; i++) {
            int rem = -arr[i];

            Set<Integer> set = new HashSet<>();

            for(int j = i+1; j<arr.length; j++) {
                int req = rem - arr[j];

                if(set.contains(req)) {
                    List<Integer> triplet = new ArrayList<>(Arrays.asList(arr[i], arr[j], req));

                    Collections.sort(triplet);
                    result.add(triplet);
                }
                set.add(arr[j]);
            }
        }
        return new ArrayList<>(result);




        /*
        // Approach: Sorting + Two-Pointer

        List<List<Integer>> result = new ArrayList<>();

        Arrays.sort(arr);
        for (int i = 0; i < arr.length-2; i++) {

            // Skip duplicate first elements
            if (i > 0 && arr[i] == arr[i - 1]) continue;

            int left = i + 1;
            int right = arr.length - 1;

            while (left < right) {

                int sum = arr[i] + arr[left] + arr[right];

                if (sum == 0) {
                    result.add(Arrays.asList(arr[i], arr[left], arr[right]));
                    left++; right--;


                    // Skip duplicate second elements
                    while (left < right &&
                            arr[left] == arr[left - 1]) {
                        left++;
                    }

                    // Skip duplicate third elements
                    while (left < right &&
                            arr[right] == arr[right + 1]) {
                        right--;
                    }
                }
                else if (sum < 0) {
                    left++;
                }
                else right--;
            }
        }
        return result;
        */
    }


    public static void main(String[] args) {

        int[] arr = {-1, 0, 1, 2, -1, -4};
        System.out.println("Array: " + Arrays.toString(arr));

        List<List<Integer>> res = findTriplet(arr);
        System.out.println("Triplets: " + res);
    }
}
