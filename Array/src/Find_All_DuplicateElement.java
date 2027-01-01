/**
 Find all duplicate element from array

 Approach: HashMap
 - Time Complexity: O(n)
 - Space Complexity: O(n)

 Approach: Negative Index Marking (Every array element must be between 1 and n)
 - Time Complexity: O(n)
 - Space Complexity: O(1)
 **/

import java.util.*;

public class Find_All_DuplicateElement {

    public static List<Integer> findAllDuplicates(int[] arr) {

        // Approach: HashMap

        ArrayList<Integer> ans = new ArrayList<>();
        Map<Integer, Integer> map = new HashMap<>();

        for(int val : arr){
            map.put(val, map.getOrDefault(val, 0) + 1);
        }
        for (Map.Entry<Integer, Integer> e : map.entrySet()) {
            if (e.getValue() == 2) {
                ans.add(e.getKey());
            }
        }
        return ans;




        /*

        // Approach: Negative Index Marking

        List<Integer> ans = new ArrayList<>();

        for (int i = 0; i < arr.length; i++) {

            int index = Math.abs(arr[i]) - 1;

            // If negative, Add duplicates into ArrayList
            if (arr[index] < 0) {
                ans.add(index + 1);
            }
            // Mark visited
            else {
                arr[index] = -arr[index];
            }
        }

        return ans;
        */
    }

    public static void main(String[] args) {

        int[] arr = {4, 3, 2, 7, 8, 2, 3, 1};
        System.out.println("Array: " + Arrays.toString(arr));

        List<Integer> res = findAllDuplicates(arr);
        System.out.println("Duplicate elements: " + res);
    }
}
