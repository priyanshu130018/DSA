/**
 Find the length of the longest valid Parentheses substring.

 Approach: Stack (Index-based)
 - Time Complexity: O(n)
 - Space Complexity: O(n)
 */

import java.util.Stack;

public class Longest_Valid_Parentheses {

    public static int longestValidParentheses(String str) {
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
    }

    public static void main(String[] args) {

        String str = ")()()";
        System.out.println("String: " + str);

        System.out.println("Longest Valid Parentheses Length: " + longestValidParentheses(str));
    }
}
