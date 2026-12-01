/**
 Given an integer array that may contain duplicates, return all possible unique permutations.

 Approach: Backtracking + Sorting + Duplicate Handling
 - Time Complexity: O(n × n!)
 - Space Complexity: O(n × k)
 where,
 k is the number of unique permutations
 */

import java.util.*;

public class Permutations_2 {

    public static List<List<Integer>> permuteUnique(int[] nums) {

        List<List<Integer>> result = new ArrayList<>();

        Arrays.sort(nums);

        boolean[] used = new boolean[nums.length];

        backtrack(nums, new ArrayList<>(), used, result);

        return result;
    }

    private static void backtrack(int[] nums,
                                  List<Integer> current,
                                  boolean[] used,
                                  List<List<Integer>> result) {

        // Base case: All elements are selected
        if (current.size() == nums.length) {
            result.add(new ArrayList<>(current));
            return;
        }

        for (int i = 0; i < nums.length; i++) {

            // Skip already used elements
            if (used[i]) {
                continue;
            }

            // Skip duplicates
            if (i > 0 &&
                    nums[i] == nums[i - 1] &&
                    !used[i - 1]) {
                continue;
            }

            used[i] = true;
            current.add(nums[i]);

            backtrack(nums, current, used, result);

            current.remove(current.size() - 1);
            used[i] = false;
        }
    }

    public static void main(String[] args) {

        int[] nums = {1, 1, 2};
        System.out.println("Array: " + Arrays.toString(nums));

        List<List<Integer>> result = permuteUnique(nums);

        System.out.println("Unique Permutations:");
        for (List<Integer> list : result) {
            System.out.println(list);
        }
    }
}
