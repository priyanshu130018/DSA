/**
 Longest Common Subsequence: Find the length of the longest subsequence common to two given strings.

 Approach: Space Optimized DP
 - Time Complexity: O(m * n)
 - Space Complexity: O(min(m, n))

 Approach: DP
 - Time Complexity: O(m * n)
 - Space Complexity: O(m * n)
 **/

public class Longest_Common_Subsequence {

    public static int longestCommonSubsequence(String s1, String s2) {
        // Approach: Dynamic Programming (Space Optimized)

        if (s2.length() > s1.length()) {
            String temp = s1;
            s1 = s2;
            s2 = temp;
        }

        int m = s1.length();
        int n = s2.length();

        int[] prev = new int[n + 1];
        int[] curr = new int[n + 1];

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {

                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    curr[j] = 1 + prev[j - 1];
                } else {
                    curr[j] = Math.max(prev[j], curr[j - 1]);
                }
            }

            int[] temp = prev;
            prev = curr;
            curr = temp;
        }

        return prev[n];


        /*
        // Approach: Dynamic Programming

        int m = s1.length();
        int n = s2.length();

        int[][] dp = new int[m + 1][n + 1];

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {

                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[i][j] = 1 + dp[i - 1][j - 1];
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }

        return dp[m][n];
        */
    }

    public static void main(String[] args) {

        String s1 = "abcde";
        String s2 = "ace";

        System.out.println("String 1: " + s1);
        System.out.println("String 2: " + s2);

        int res = longestCommonSubsequence(s1, s2);
        System.out.println("Length of LCS: " + res);
    }
}
