/**
 Lexicographically Smallest String After K Adjacent Swaps
 Find the lexicographically smallest string possible by performing at most k adjacent swaps.

 Approach:
 - Time Complexity: O(n²)
 - Space Complexity: O(n)
 */

public class Lexicographically_SmallestString {

    public static String smallestString(String s, int k) {
        StringBuilder sb = new StringBuilder(s);

        int n = sb.length();

        for (int i = 0; i < n && k > 0; i++) {

            int minIndex = i;

            // Find Smallest character within k swaps
            for (int j = i + 1; j < n && j - i <= k; j++) {
                if (sb.charAt(j) < sb.charAt(minIndex)) {
                    minIndex = j;
                }
            }

            // Number of swaps required
            int swaps = minIndex - i;

            char ch = sb.charAt(minIndex);

            // Shift characters to the right
            for (int j = minIndex; j > i; j--) {
                sb.setCharAt(j, sb.charAt(j - 1));
            }

            sb.setCharAt(i, ch);

            // Update remaining swaps
            k -= swaps;
        }

        return sb.toString();
    }

    public static void main(String[] args) {

        String str = "4321";
        int k = 4;
        System.out.println("String: " + str);

        System.out.println(smallestString(str, k));
    }
}
