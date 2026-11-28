/**
 Given a directed graph representing course prerequisites, determine whether
 all courses can be completed. An edge u -> v means course u must be
 completed before course v.

 Approach: Kahn's Algorithm (BFS) using indegrees to detect directed cycles.

 - Time Complexity: O(V + E)
 - Space Complexity: O(V + E)
 **/

import java.util.*;

public class Course_Schedule {

    public static boolean canFinish(int V, int[][] prerequisites) {

        List<List<Integer>> adj = new ArrayList<>();
        int[] indegree = new int[V];

        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }

        // Build graph: prerequisite -> course
        for (int[] prerequisite : prerequisites) {
            int course = prerequisite[0];
            int pre = prerequisite[1];

            adj.get(pre).add(course);
            indegree[course]++;
        }

        Queue<Integer> queue = new LinkedList<>();

        for (int i = 0; i < V; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        int completed = 0;

        while (!queue.isEmpty()) {

            int node = queue.poll();
            completed++;

            for (int neighbor : adj.get(node)) {
                indegree[neighbor]--;

                if (indegree[neighbor] == 0) {
                    queue.offer(neighbor);
                }
            }
        }

        return completed == V;
    }

    public static void main(String[] args) {

        int V = 4;

        int[][] prerequisites = {
                {1, 0},
                {2, 1},
                {3, 2}
        };

        System.out.println("Can Finish All Courses: "
                + canFinish(V, prerequisites));
    }
}