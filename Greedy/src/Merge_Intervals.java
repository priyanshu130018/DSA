/**
 Merge all overlapping intervals and return the non-overlapping intervals.

 Approach: Sorting + Greedy
 - Time Complexity: O(n log n)
 - Space Complexity: O(n)
 **/

import java.util.*;

public class Merge_Intervals {

    public static int[][] merge(int[][] intervals) {

        if (intervals.length <= 1) return intervals;

        // Sort the intervals by comparing start elements
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        // Arrays.sort(intervals, (a, b) -> a[0] - b[0]);

        List<List<Integer>> res = new ArrayList<>();

        int start = intervals[0][0];
        int end = intervals[0][1];

        for(int i=1; i<intervals.length; i++) {

            int curStart = intervals[i][0];
            int curEnd = intervals[i][1];

            // If intervals overlap, merge them
            if(curStart <= end) {
                start = Math.min(start, curStart);
                end = Math.max(end, curEnd);
            }
            else {
                res.add(Arrays.asList(start, end));

                start = intervals[i][0];
                end = intervals[i][1];
            }
        }
        res.add(Arrays.asList(start, end));

        int[][] ans = new int[res.size()][2];
        for (int i = 0; i < res.size(); i++) {
            ans[i][0] = res.get(i).get(0);
            ans[i][1] = res.get(i).get(1);
        }

        return ans;
    }

    public static void main(String[] args) {

        int[][] intervals = {
                {1, 3},
                {2, 6},
                {8, 10},
                {15, 18}
        };
        System.out.println("Intervals: " + Arrays.deepToString(intervals));

        int[][] result = merge(intervals);
        System.out.println("Merged Intervals: " + Arrays.deepToString(result));
    }
}
