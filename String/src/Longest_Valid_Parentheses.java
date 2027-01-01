/**
 Find the length of the longest valid Parentheses substring.

 Approach: DP
 - Time Complexity: O(n)
 - Space Complexity: O(n)

 Approach: Stack (Index-based)
 - Time Complexity: O(n)
 - Space Complexity: O(n)
 */

import java.util.Stack;

public class Longest_Valid_Parentheses {

    public static int longestValidParentheses(String str) {

        // Approach: DP

        int n = str.length();
        int[] dp = new int[n];

        int maxLength = 0;
        for (int i = 1; i < n; i++) {

            if (str.charAt(i) == ')') {

                // Case 1: Previous character is '('
                if (str.charAt(i - 1) == '(') {

                    dp[i] = 2;

                    if (i >= 2) {
                        dp[i] += dp[i - 2];
                    }
                }

                // Case 2: Previous character is ')'
                else if (dp[i - 1] > 0) {

                    int previousLength = dp[i - 1];
                    int openIndex = i - previousLength - 1;

                    if (openIndex >= 0 && str.charAt(openIndex) == '(') {

                        dp[i] = dp[i - 1] + 2;

                        if (openIndex > 0) {
                            dp[i] += dp[openIndex - 1];
                        }
                    }
                }

                maxLength = Math.max(maxLength, dp[i]);
            }
        }

        return maxLength;



        /*
        // Approach: Stack using Index

        Stack<Integer> stack = new Stack<>();

        stack.push(-1);

        int maxLength = 0;
        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (ch == '(') {
                stack.push(i);

            } else {
                stack.pop();

                if (stack.isEmpty()) {
                    stack.push(i);

                } else {
                    int length = i - stack.peek();
                    maxLength = Math.max(maxLength, length);
                }
            }
        }

        return maxLength;
        */
    }

    public static void main(String[] args) {

        String str = ")()()";
        System.out.println("String: " + str);

        System.out.println("Longest Valid Parentheses Length: " + longestValidParentheses(str));
    }
}
