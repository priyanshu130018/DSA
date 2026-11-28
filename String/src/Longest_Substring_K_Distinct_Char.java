/**
 Longest Substring with K Distinct Elements
 Find the longest substring that contains at most k distinct characters

 Approach 1: Sliding Window + HashMap
 - Time Complexity: O(n)
 - Space Complexity: O(k)
 where
 k = maximum number of distinct characters allowed in the substring

 Approach 2: Brute Force + HashMap
 - Time Complexity: O(n²)
 - Space Complexity: O(k)
 **/

import java.util.HashMap;

public class Longest_Substring_K_Distinct_Char {

    public static String longestKSubstring(String s, int k) {
        // Approach 1: Sliding Window + HashMap

        if (s == null || s.isEmpty() || k == 0) return "";

        HashMap<Character, Integer> map = new HashMap<>();
        int left = 0, maxLen = 0, start = 0;

        for (int right = 0; right < s.length(); right++) {

            char rightChar = s.charAt(right);
            map.put(rightChar, map.getOrDefault(rightChar, 0) + 1);

            // Shrink window if distinct characters exceed k
            while (map.size() > k) {

                char leftChar = s.charAt(left);
                map.put(leftChar, map.get(leftChar) - 1);

                if (map.get(leftChar) == 0) {
                    map.remove(leftChar);
                }
                left++;
            }

            // Update max window
            if (right - left + 1 > maxLen) {
                maxLen = right - left + 1;
                start = left;
            }
        }
        return s.substring(start, start + maxLen);


        /*
        // Approach 2: Brute Force + HashMap

        String res = "";
        for (int left = 0; left < s.length(); left++) {
            HashMap<Character, Integer> map = new HashMap<>();

            for (int j = left; j < s.length(); j++) {
                map.put(s.charAt(j),
                        map.getOrDefault(s.charAt(j), 0) + 1);

                if (map.size() > k) break;

                if (j - left + 1 > res.length()) {
                    res = s.substring(left, j + 1);
                }
            }
        }
        */
    }

    public static void main(String[] args) {

        String s = "aabcbcd";
        int k = 2;
        System.out.println("Strings: " + s);

        String res = longestKSubstring(s, k);
        System.out.println("Longest Substring with distinct character: " + res);
    }
}