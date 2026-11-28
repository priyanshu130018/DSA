/**
 Find the minimum number of jumps needed to reach the last index of array
 Each value of array represents the max number of positions you can jump forward

 Approach: Greedy
 - Time Complexity: O(n)
 - Space Complexity: O(1)
 **/

import java.util.*;

public class Jump_Game_2 {

    //
    public static int minJump(int[] arr) {

        if (arr.length <= 1) return 0;

        int jump = 0;
        int currentEnd = 0;
        int maxReach = 0;

        for (int i = 0; i < arr.length - 1; i++) {

            maxReach = Math.max(maxReach, i + arr[i]);

            if (i == currentEnd) {
                jump++;
                currentEnd = maxReach;
            }
        }

        return jump;
    }



    //
    public int jump(int[] nums) {

        if(nums.length == 1) return 0;

        return solve(0, 0, 0, nums);
    }

    public int solve(int start, int end, int count, int[] nums){

        if(end >= nums.length-1){
            return count;
        }

        int maxReach = 0;
        for(int i = start; i <= end; i++){
            maxReach = Math.max(maxReach, i + nums[i]);
        }
        return solve(end+1, maxReach, count+1, nums);
    }

    public static void main(String[] args) {

        int[] arr = {3, 4, 2, 1, 2, 1, 5, 1};
        System.out.println("Array : " + Arrays.toString(arr));

        System.out.println("Minimum Jumps : " + minJump(arr));
    }
}
