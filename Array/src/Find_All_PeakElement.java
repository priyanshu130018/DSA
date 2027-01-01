/**
 Find all peak elements from the given array

 Approach: Linear Search
 - Time Complexity: O(n)
 - Space Complexity: O(k)
 **/

import java.util.*;

public class Find_All_PeakElement {

    public static List<Integer> findPeakEleAll(int[] arr) {

        List<Integer> ans = new ArrayList<>();

        for (int i = 0; i < arr.length; i++) {

            if ((i == 0 || arr[i] > arr[i - 1]) &&
                    (i == arr.length - 1 || arr[i] > arr[i + 1])) {
                ans.add(arr[i]);
            }
        }
        return ans;
    }

    public static void main(String[] args) {

        int[] arr = {1, 3, 2, 4, 6, 5, 2};
        System.out.println("Array:" + Arrays.toString(arr));

        System.out.println("Peak elements are: " + findPeakEleAll(arr));
    }
}

