/**
 Pascal's Triangle
 Generate and return the first numRows of Pascal's Triangle, where each row starts and ends with 1
 and every middle element is the sum of the two elements directly above it in the previous rows.

 Approach: Dynamic Programming (Bottom-Up)
 - Time Complexity: O(n²)
 - Space Complexity: O(n²)
 */

import java.util.*;

public class Pascals_Triangle_1 {

    public static List<List<Integer>> generate(int numRows) {

        List<List<Integer>> res = new ArrayList<>();

        for (int i = 0; i < numRows; i++) {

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

        return res;
    }

    public static void main(String[] args) {

        int numRows = 5;

        List<List<Integer>> result = generate(numRows);
        System.out.println("Pascal's Triangle:");

        for (List<Integer> row : result) {
            System.out.println(row);
        }
    }
}
