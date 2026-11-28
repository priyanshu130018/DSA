/**
 Given a begin word, an end word, and a dictionary, find the minimum number
 of transformations needed to change beginWord into endWord. Each step changes
 one character, and every intermediate word must exist in the dictionary.

 Approach: BFS

 - Time Complexity: O(N * L * 26), where N is the number of words and L is word length
 - Space Complexity: O(N * L)
 **/

import java.util.*;

public class Word_Ladder {

    public static int ladderLength(
            String beginWord, String endWord, List<String> wordList) {

        Set<String> wordSet = new HashSet<>(wordList);

        if (!wordSet.contains(endWord)) {
            return 0;
        }

        Queue<String> queue = new LinkedList<>();
        queue.offer(beginWord);

        Set<String> visited = new HashSet<>();
        visited.add(beginWord);

        int steps = 1;

        while (!queue.isEmpty()) {

            int size = queue.size();

            for (int i = 0; i < size; i++) {

                String word = queue.poll();

                if (word.equals(endWord)) {
                    return steps;
                }

                char[] chars = word.toCharArray();

                for (int j = 0; j < chars.length; j++) {

                    char original = chars[j];

                    for (char c = 'a'; c <= 'z'; c++) {

                        if (c == original) {
                            continue;
                        }

                        chars[j] = c;
                        String nextWord = new String(chars);

                        if (wordSet.contains(nextWord)
                                && visited.add(nextWord)) {
                            queue.offer(nextWord);
                        }
                    }

                    chars[j] = original;
                }
            }

            steps++;
        }

        return 0;
    }

    public static void main(String[] args) {

        String beginWord = "hit";
        String endWord = "cog";

        List<String> wordList = Arrays.asList("hot", "dot", "dog", "lot", "log", "cog");

        int result = ladderLength(beginWord, endWord, wordList);
        System.out.println("Shortest Transformation Length: " + result);
    }
}