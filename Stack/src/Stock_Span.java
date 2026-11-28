/**
 Given an array of daily stock prices, calculate the stock span for each day.

 The span of a stock on a particular day is the number of consecutive days (including the current day)
 for which the stock price was less than or equal to today's price.

 Approach: Monotonic Stack
 - Time Complexity: O(n)
 - Space Complexity: O(n)
 */

import java.util.Arrays;
import java.util.Stack;

public class Stock_Span {

    public static int[] calcSpan(int[] price) {

        Stack<Integer> stack = new Stack<>();

        int[] span = new int[price.length];

        for (int i = 0; i < price.length; i++) {

            while (!stack.empty() && price[stack.peek()] <= price[i]) {

                stack.pop();
            }

            if(stack.isEmpty()) {
                span[i] = i + 1;
            } else {
                span[i] = i - stack.peek();
            }

            stack.push(i);
        }
        return span;
    }

    public static void main(String[] args) {

        int[] prices = {100, 80, 60, 70, 60, 75, 85};
        System.out.println("Stock : " + Arrays.toString(prices));

        int[] res = calcSpan(prices);
        System.out.println("Span Stock: " + Arrays.toString(res));
    }
}


