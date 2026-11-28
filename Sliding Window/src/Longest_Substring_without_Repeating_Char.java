/**
 Find the length of longest substring without repeating characters

 Approach: Sliding Window + HashMap
 - Time Complexity: O(n)
 - Space Complexity: O(k)

 where
 k = number of distinct characters possible in the input/window
 **/

import java.util.HashMap;
import java.util.Map;


public class Longest_Substring_without_Repeating_Char {

    // Approach: Sliding Window + HashMap
    public static int lengthOfLongestSubstring(String s) {

        Map<Character, Integer> lastSeen = new HashMap<>();

        int left = 0;
        int maxLength = 0;

        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);

            if (lastSeen.containsKey(ch)) {
                left = Math.max(left, lastSeen.get(ch) + 1);
            }

            lastSeen.put(ch, right);

            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }

    public static void main(String[] args) {

        String s = "abcbdebcd";
        System.out.println("Strings: " + s);

        System.out.println("Longest Substring with distinct character: " + lengthOfLongestSubstring(s));

    }
}
