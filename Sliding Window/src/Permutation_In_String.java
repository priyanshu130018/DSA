/**
 Given two strings s1 and s2, check if s2 contains a substring that is a permutation of s1

 Approach: Sliding Window + Array
 - Time Complexity: O(n)
 - Space Complexity: O(1)
 **/

import java.util.Arrays;

public class Permutation_In_String {

    public static boolean checkInclusion(String s1, String s2) {
        // Approach: Sliding Window + Array

        if (s1.length() > s2.length()) {
            return false;
        }

        int[] freq1 = new int[26];
        int[] freq2 = new int[26];

        // Count characters in s1
        for (char c : s1.toCharArray()) {
            freq1[c - 'a']++;
        }

        int k = s1.length();

        for (int right = 0; right < s2.length(); right++) {

            // Add the new character
            freq2[s2.charAt(right) - 'a']++;

            // Remove the character leaving the window
            if (right >= k) {
                freq2[s2.charAt(right - k) - 'a']--;
            }

            // Compare once the window reaches size k
            if (right >= k - 1 &&
                    Arrays.equals(freq1, freq2)) {
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) {

        String s1 = "ab";
        String s2 = "eidbaooo";

        System.out.println("String s1: " + s1);
        System.out.println("String s2: " + s2);

        boolean res = checkInclusion(s1, s2);
        if (res) {
            System.out.println("Permutation exists");
        } else {
            System.out.println("Permutation does not exist");
        }
    }
}
