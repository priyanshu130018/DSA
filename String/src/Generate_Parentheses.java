/**
 Generate all combinations of well-formed parentheses for n pairs of parentheses

 Approach: Recursion + Backtracking
 - Time Complexity: O(n * Cn)
 - Space Complexity: O(n)

 Approach: DP
 - Time Complexity: O(n * Cn)
 - Space Complexity: O(n * Cn)

 where
 Cn = Number of valid combinations
 */

import java.util.ArrayList;
import java.util.List;

public class Generate_Parentheses {

    // Approach: Recursion + Backtracking
    public static List<String> generateParenthesis(int n) {

        List<String> res = new ArrayList<>();
        StringBuilder str = new StringBuilder();

        extend(res, str, 0, 0, n);
        return res;
    }

    public static void extend(List<String> res, StringBuilder str, int open, int close, int n) {

        if (str.length() == 2 * n) {
            res.add(str.toString());
            return;
        }

        if (open < n) {
            str.append("(");
            extend(res, str, open + 1, close, n);

            // Backtracking
            str.deleteCharAt(str.length() - 1);
        }

        if (close < open) {
            str.append(")");
            extend(res, str, open, close + 1, n);

            // Backtracking
            str.deleteCharAt(str.length() - 1);
        }
    }





    /*
    // Approach: DP

    public static List<String> generate_Parenthesis(int n) {

        List<List<String>> dp = new ArrayList<>();

        // Base case
        dp.add(new ArrayList<>());
        dp.get(0).add("");


        for (int i = 1; i <= n; i++) {

            List<String> current = new ArrayList<>();

            for (int j = 0; j < i; j++) {

                for (String left : dp.get(j)) {

                    for (String right : dp.get(i-1-j)) {

                        current.add("(" + left + ")" + right);
                    }
                }
            }

            dp.add(current);
        }
        return dp.get(n);
    }
    */

    public static void main(String[] args) {

        int n = 3;
        List<String> result = generateParenthesis(n);

        System.out.println(result);
    }
}
