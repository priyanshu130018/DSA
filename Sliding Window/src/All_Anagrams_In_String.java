/**
 Find All Anagrams in a String

 Approach: Sliding Window + Character Frequency Array
 - Time Complexity: O(n)
 - Space Complexity: O(1)
 **/

import java.util.*;

public class All_Anagrams_In_String {

    public static List<Integer> findAnagrams(String s, String p) {

        List<Integer> result = new ArrayList<>();

        if (p.length() > s.length()) {
            return result;
        }

        int[] freqP = new int[26];
        int[] freqS = new int[26];

        // Count characters in p
        for (char c : p.toCharArray()) {
            freqP[c - 'a']++;
        }

        int k = p.length();

        for (int right = 0; right < s.length(); right++) {

            // Add the incoming character
            freqS[s.charAt(right) - 'a']++;

            // Remove the outgoing character
            if (right >= k) {
                freqS[s.charAt(right - k) - 'a']--;
            }

            // Check each complete window
            if (right >= k - 1 &&
                    Arrays.equals(freqP, freqS)) {

                result.add(right - k + 1);
            }
        }

        return result;
    }

    public static void main(String[] args) {

        String s = "cbaebabacd";
        String p = "abc";

        List<Integer> res = findAnagrams(s, p);

        System.out.println("Anagram starting indices: " + res);
    }
}