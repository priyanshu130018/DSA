/**
 Find four numbers whose sum equals the target

 Approach: HashSet
 - Time Complexity: O(n²)
 - Space Complexity: O(n)

 Approach: Sorting + Two-Pointer
 - Time Complexity: O(n³)
 - Space Complexity: O(1) auxiliary space (excluding output)
 */

import java.util.*;

public class Find_4Sum {

    public static List<List<Integer>> findQuadruplet(int[] arr, int target) {

        // Approach: HashSet

        Set<List<Integer>> result = new HashSet<>();

        for (int i = 0; i < arr.length - 3; i++) {

            for (int j = i + 1; j < arr.length - 2; j++) {

                long rem = (long) target - arr[i] - arr[j];

                Set<Long> set = new HashSet<>();

                for (int k = j + 1; k < arr.length; k++) {

                    long req = rem - arr[k];

                    if (set.contains(req)) {

                        List<Integer> quad = Arrays.asList(
                                arr[i], arr[j], (int) req, arr[k]
                        );

                        Collections.sort(quad);
                        result.add(quad);
                    }

                    set.add((long) arr[k]);
                }
            }
        }

        return new ArrayList<>(result);




        /*
        // Approach: Sorting + Two-Pointer

        List<List<Integer>> result = new ArrayList<>();

        Arrays.sort(arr);

        for (int i = 0; i < arr.length-3; i++) {

            // Skip duplicate first elements
            if (i > 0 && arr[i] == arr[i - 1]) {
                continue;
            }

            for (int j = i + 1; j < arr.length-2; j++) {

                // Skip duplicate second elements
                if (j > i + 1 && arr[j] == arr[j - 1]) {
                    continue;
                }

                int left = j + 1;
                int right = arr.length - 1;

                while (left < right) {

                    long sum = (long) arr[i] + arr[j] + arr[left] + arr[right];

                    if (sum == target) {
                        result.add(Arrays.asList(arr[i], arr[j], arr[left], arr[right]));
                        left++;
                        right--;

                        // Skip duplicate third elements
                        while (left < right && arr[left] == arr[left - 1]) {
                            left++;
                        }

                        // Skip duplicate fourth elements
                        while (left < right && arr[right] == arr[right + 1]) {
                            right--;
                        }
                    }
                    else if (sum < target) {
                        left++;
                    }
                    else right--;
                }
            }
        }
        return result;
         */
    }


    public static void main(String[] args) {

        int[] arr = {1, 0, -1, 0, -2, 2};
        int target = 0;
        System.out.println("Array: " + Arrays.toString(arr));

        List<List<Integer>> res = findQuadruplet(arr, target);
        System.out.println("Quadruplets: " + res);
    }
}