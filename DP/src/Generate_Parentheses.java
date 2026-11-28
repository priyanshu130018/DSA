/**
 Generate all combinations of well-formed parentheses for n pairs of parentheses

 Approach: DP
 - Time Complexity: O(n * Cn)
 - Space Complexity: O(n * Cn)

 where
 Cn = Number of valid combinations
 */

import java.util.ArrayList;
import java.util.List;

public class Generate_Parentheses {

    public static List<String> generateParenthesis(int n) {

        List<List<String>> dp = new ArrayList<>();

        // Base case
        dp.add(new ArrayList<>());
        dp.get(0).add("");

        // Build solutions from 1 to n
        for (int i = 1; i <= n; i++) {

            List<String> current = new ArrayList<>();

            for (int j = 0; j < i; j++) {

                for (String left : dp.get(j)) {

                    for (String right : dp.get(i - 1 - j)) {

                        current.add("(" + left + ")" + right);
                    }
                }
            }

            dp.add(current);
        }

        return dp.get(n);
    }

    public static void main(String[] args) {

        int n = 3;
        List<String> result = generateParenthesis(n);

        System.out.println(result);
    }
}
