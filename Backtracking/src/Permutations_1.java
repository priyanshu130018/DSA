/**
 Given an array of distinct integers, Return all possible permutations

 Approach: Backtracking
 - Time Complexity: O(n × n!)
 - Space Complexity: O(n × n!)
 */

import java.util.*;

public class Permutations_1 {

    public static List<List<Integer>> permute(int[] nums) {

        List<List<Integer>> result = new ArrayList<>();

        backtrack(nums, new ArrayList<>(), result);

        return result;
    }

    private static void backtrack(int[] nums,
                                  List<Integer> current,
                                  List<List<Integer>> result) {

        // Base case: All elements are selected
        if (current.size() == nums.length) {
            result.add(new ArrayList<>(current));
            return;
        }

        for (int num : nums) {

            // Skip already used numbers
            if (current.contains(num)) {
                continue;
            }

            current.add(num);

            backtrack(nums, current, result);

            current.remove(current.size() - 1);
        }
    }

    public static void main(String[] args) {

        int[] nums = {1, 2, 3};
        System.out.println("Array: " + Arrays.toString(nums));

        List<List<Integer>> result = permute(nums);

        System.out.println("All Permutations:");
        for (List<Integer> list : result) {
            System.out.println(list);
        }
    }
}
