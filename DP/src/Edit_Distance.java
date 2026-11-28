/**
 Given two strings word1 and word2, return the minimum number of operations
 required to convert word1 into word2. Allowed operations are insertion, deletion, and replacement.

 Approach: Bottom-Up DP
 - Time Complexity: O(m * n)
 - Space Complexity: O(min(m, n))
 **/


public class Edit_Distance {

    public static int minDistance(String word1, String word2) {

        if (word2.length() > word1.length()) {
            String temp = word1;
            word1 = word2;
            word2 = temp;
        }

        int m = word1.length();
        int n = word2.length();

        int[] prev = new int[n + 1];
        int[] curr = new int[n + 1];

        // Base case: converting an empty string to word2's prefixes
        for (int j = 0; j <= n; j++) {
            prev[j] = j;
        }

        for (int i = 1; i <= m; i++) {
            // Base case: converting word1's prefix to an empty string
            curr[0] = i;

            for (int j = 1; j <= n; j++) {
                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    curr[j] = prev[j - 1];
                } else {
                    int insert = curr[j - 1];
                    int delete = prev[j];
                    int replace = prev[j - 1];

                    curr[j] = 1 + Math.min(insert,
                            Math.min(delete, replace));
                }
            }

            int[] temp = prev;
            prev = curr;
            curr = temp;
        }

        return prev[n];
    }

    public static void main(String[] args) {

        String word1 = "horse";
        String word2 = "ros";

        System.out.println("String 1: " + word1);
        System.out.println("String 2: " + word2);

        System.out.println(minDistance(word1, word2));
    }
}