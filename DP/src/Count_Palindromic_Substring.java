/**
 Count the total number of palindromic substrings in a string

 Approach: DP
 - Time Complexity: O(n²)
 - Space Complexity: O(n²)
 **/

public class Count_Palindromic_Substring {

    public static int count_Palindrome(String str) {
        // Approach: Dynamic Programming

        int n = str.length();
        boolean[][] dp = new boolean[n][n];
        int count = 0;

        for (int len = 1; len <= n; len++) {
            for (int i = 0; i + len - 1 < n; i++) {
                int j = i + len - 1;

                if (str.charAt(i) == str.charAt(j)) {
                    if (len <= 2 || dp[i + 1][j - 1]) {
                        dp[i][j] = true;
                        count++;
                    }
                }
            }
        }
        return count;
    }

    public static void main(String[] args) {
        String str = "aaa";
        System.out.println("String: " + str);

        int ans = count_Palindrome(str);
        System.out.println("Total Palindromic Substrings = " + ans);
    }
}