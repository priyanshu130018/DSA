/**
 Determine whether it is possible to reach any index whose value is 0.
 Each value of array represents the maximum number of positions you can jump left or right.

 Approach: DFS
 - Time Complexity: O(n)
 - Space Complexity: O(n)
 */

import java.util.*;

public class Jump_Game_3 {

    public static boolean canReach(int[] arr, int start) {

        boolean[] visited = new boolean[arr.length];

        return dfs(arr, start, visited);
    }

    public static boolean dfs(int[] arr, int i, boolean[] visited) {

        if (i < 0 || i >= arr.length) return false;

        if (visited[i]) {
            return false;
        }

        visited[i] = true;

        if (arr[i] == 0) {
            return true;
        }

        // Try jumping right or left
        return dfs(arr, i + arr[i], visited)
                || dfs(arr, i - arr[i], visited);
    }

    public static void main(String[] args) {

        int[] arr = {4, 2, 3, 0, 3, 1, 2};
        int start = 5;

        System.out.println("Array: " + Arrays.toString(arr));
        System.out.println("Start: " + start);

        boolean result = canReach(arr, start);
        System.out.println("Can Reach Zero: " + result);
    }
}
