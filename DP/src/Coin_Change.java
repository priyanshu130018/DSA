/**
 Find the minimum number of coins needed to make the given amount.
 If the amount cannot be formed, return -1.

 Approach: DP
 - Time Complexity: O(n * m)
 - Space Complexity: O(m)
 where m = amount
 **/

import java.util.Arrays;

public class Coin_Change {

    public static int coinChange(int[] coins, int amount) {

        int[] dp = new int[amount + 1];
        Arrays.fill(dp, amount + 1);

        dp[0] = 0;

        for (int i = 1; i <= amount; i++) {
            for (int coin : coins) {
                if (coin <= i) {
                    dp[i] = Math.min(dp[i], dp[i - coin] + 1);
                }
            }
        }

        return dp[amount] > amount ? -1 : dp[amount];
    }

    public static void main(String[] args) {

        int[] coins = {1, 2, 5};
        int amount = 11;

        System.out.println("Coins: " + Arrays.toString(coins));
        System.out.println("Amount: " + amount);

        int res = coinChange(coins, amount);
        System.out.println("Minimum Coins: " + res);
    }
}
