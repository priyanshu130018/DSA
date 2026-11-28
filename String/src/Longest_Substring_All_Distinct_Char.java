/**
 Longest Substring with All Distinct Elements
 Find the longest substring without repeating characters or No character is repeated

 Approach: Sliding Window + HashSet
 - Time Complexity: O(n)
 - Space Complexity: O(k)
 where
 k = number of distinct characters possible in the input/window
 **/

import java.util.HashSet;
import java.util.Set;

public class Longest_Substring_All_Distinct_Char {

    public static String longestSubstring(String s) {
        // Approach: Sliding Window + HashSet

        if (s == null || s.isEmpty()) return "";

        Set<Character> set = new HashSet<>();
        int i = 0, maxLen = 0, start = 0;

        for (int j = 0; j < s.length(); j++) {
            char ch = s.charAt(j);

            // Shrink the window until the duplicate is removed
            while (set.contains(ch)) {
                set.remove(s.charAt(i));
                i++;
            }

            set.add(ch);

            // Update the longest valid window
            if (j - i + 1 > maxLen) {
                maxLen = j - i + 1;
                start = i;
            }
        }
        return s.substring(start, start + maxLen);
    }

    public static void main(String[] args) {

        String s = "aabcda";
        System.out.println("Strings: " + s);

        String res = longestSubstring(s);
        System.out.println("Longest Substring with distinct character: " + res);

    }
}