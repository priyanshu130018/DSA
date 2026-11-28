/**
 Determine the minimum number of jumps required to reach the last index.
 From index i, you can jump to:
 1) i - 1
 2) i + 1
 3) Any index j where arr[i] == arr[j]

 Approach: BFS + HashMap
 - Time Complexity: O(n)
 - Space Complexity: O(n)
 */

import java.util.*;

public class Jump_Game_4 {

    public static int minJumps(int[] arr) {

        int n = arr.length;

        if (n <= 1) {
            return 0;
        }

        // Store indices having the same value
        Map<Integer, List<Integer>> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            map.computeIfAbsent(arr[i], k -> new ArrayList<>()).add(i);
        }

        boolean[] visited = new boolean[n];
        Queue<Integer> queue = new LinkedList<>();

        queue.offer(0);
        visited[0] = true;

        int jumps = 0;
        while (!queue.isEmpty()) {

            int size = queue.size();

            for (int i = 0; i < size; i++) {
                int index = queue.poll();

                if (index == n - 1) {
                    return jumps;
                }

                // Jump to index - 1
                if (index - 1 >= 0 && !visited[index - 1]) {
                    visited[index - 1] = true;
                    queue.offer(index - 1);
                }

                // Jump to index + 1
                if (index + 1 < n && !visited[index + 1]) {
                    visited[index + 1] = true;
                    queue.offer(index + 1);
                }

                // Jump to all indices having the same value
                List<Integer> sameValueIndices = map.get(arr[index]);

                for (int next : sameValueIndices) {

                    if (!visited[next]) {
                        visited[next] = true;
                        queue.offer(next);
                    }
                }
                map.remove(arr[index]);
            }

            jumps++;
        }

        return -1;
    }

    public static void main(String[] args) {

        int[] arr = {100, -23, -23, 404, 100, 23, 23, 23, 3, 404};
        System.out.println("Array: " + Arrays.toString(arr));

        int result = minJumps(arr);
        System.out.println("Minimum Jumps: " + result);
    }
}