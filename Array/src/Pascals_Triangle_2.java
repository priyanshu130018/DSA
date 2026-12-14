/**
 Pascal's Triangle 2
 Find and return that particular row of Pascal's Triangle at the given index rowIndex.
 Return only that specific row instead of the entire triangle.

 Approach: Dynamic Programming (Bottom-Up)
 - Time Complexity: O(n²)
 - Space Complexity: O(n²)
 */

import java.util.*;

public class Pascals_Triangle_2 {

    public static List<Integer> getRow(int rowIndex) {

        List<List<Integer>> res = new ArrayList<>();

        for (int i = 0; i <= rowIndex; i++) {

            List<Integer> temp = new ArrayList<>();

            for (int j = 0; j <= i; j++) {

                if (j == 0 || j == i) {
                    temp.add(1);
                }
                else {
                    temp.add(res.get(i-1).get(j-1) + res.get(i-1).get(j));
                }
            }

            res.add(temp);
        }

        return res.get(rowIndex);
    }

    public static void main(String[] args) {

        int rowIndex = 4;
        System.out.println("Row Index: " + rowIndex);

        List<Integer> result = getRow(rowIndex);
        System.out.println("Pascal's Triangle Row: " + result);
    }
}
