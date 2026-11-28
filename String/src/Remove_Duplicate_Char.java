/**
 Remove duplicate characters from a string while preserving
 the original order of characters.

 Approach: LinkedHashSet
 - Time Complexity: O(n)
 - Space Complexity: O(n)

 Approach: Boolean Array
 - Time Complexity: O(n)
 - Space Complexity: O(1)

 Approach: Two Pointer
 - Time Complexity: O(n²)
 - Space Complexity: O(n)
 */

import java.util.LinkedHashSet;

public class Remove_Duplicate_Char {

    public static String RemoveDuplicate(String s) {
        // Approach: LinkedHashSet

        LinkedHashSet<Character> set = new LinkedHashSet<>();

        for (int i = 0; i < s.length(); i++) {
            set.add(s.charAt(i));
        }

        StringBuilder res = new StringBuilder();

        for (char ch : set) {
            res.append(ch);
        }

        return res.toString();



        /*
        // Approach: Boolean Array (ASCII)

        boolean[] visited = new boolean[256];

        StringBuilder res = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (!visited[ch]) {
                res.append(ch);
                visited[ch] = true;
            }
        }

        return res.toString();
        */



        /*
        // Approach: Two Pointer

        StringBuilder res = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {

            boolean duplicate = false;
            for (int j = 0; j < res.length(); j++) {

                if (s.charAt(i) == res.charAt(j)) {
                    duplicate = true;
                    break;
                }
            }

            if (!duplicate) {
                res.append(s.charAt(i));
            }
        }

        return res.toString();
        */
    }

    public static void main(String[] args) {

        String str = "programming";
        System.out.println("String: " + str);

        String result = RemoveDuplicate(str);
        System.out.println("After Removing Duplicates: " + result);
    }
}
