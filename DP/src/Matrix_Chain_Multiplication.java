/**
 Given an array arr representing matrix dimensions, find the minimum number of scalar
 multiplications required to multiply the chain of matrices.
 Matrix i has dimensions arr[i-1] x arr[i]

 Approach: Bottom-Up DP
 - Time Complexity: O(n^3)
 - Space Complexity: O(n^2)
 **/

public class Matrix_Chain_Multiplication {

    public static int matrixChainMultiplication(int[] arr) {
        int n = arr.length;

        if (n <= 2) {
            return 0;
        }

        int[][] dp = new int[n][n];

        for (int length = 2; length < n; length++) {
            for (int i = 1; i + length - 1 < n; i++) {
                int j = i + length - 1;
                dp[i][j] = Integer.MAX_VALUE;

                for (int k = i; k < j; k++) {
                    int cost = dp[i][k]
                            + dp[k + 1][j]
                            + arr[i - 1] * arr[k] * arr[j];

                    dp[i][j] = Math.min(dp[i][j], cost);
                }
            }
        }

        return dp[1][n - 1];
    }

    public static void main(String[] args) {

        int[] arr = {40, 20, 30, 10, 30};
        System.out.println("Array: " + java.util.Arrays.toString(arr));

        int ans = matrixChainMultiplication(arr);
        System.out.println("Minimum Multiplication Cost: " + ans);
    }
}