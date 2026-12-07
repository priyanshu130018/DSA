/**
 Give candies to children such that each child gets at least one candy
 and children with higher ratings get more candies than their neighbors.

 Approach: Greedy – Slope-Based (Single Pass)
 - Time Complexity: O(n)
 - Space Complexity: O(1)

 Approach: Greedy – Two-Pass Approach
 - Time Complexity: O(n)
 - Space Complexity: O(n)
 **/

import java.util.*;

public class Candy {

    public static int candy(int[] ratings) {

        // Approach: Greedy – Slope-Based (Single Pass)
        int totalcost = 1;
        int up = 0;
        int down = 0;
        int peak = 0;

        for (int i=1; i<ratings.length; i++) {

            if(ratings[i-1] < ratings[i]) {
                up++;
                peak = up;
                down = 0;
                totalcost += up + 1;
            }

            else if(ratings[i-1] == ratings[i]) {
                up=0;
                down=0;
                peak=0;
                totalcost += 1;
            }
            else {
                up=0;
                down++;
                totalcost += down + (down > peak ? 1 : 0);
            }
        }
        return totalcost;

        /*

        // Approach: Greedy – Two-Pass Approach

        int n = ratings.length;

        int[] candies = new int[n];
        Arrays.fill(candies, 1);

        // Left to right traversal
        for (int i = 1; i < n; i++) {
            if (ratings[i] > ratings[i - 1]) {
                candies[i] = candies[i - 1] + 1;
            }
        }

        // Right to left traversal
        for (int i = n - 2; i >= 0; i--) {
            if (ratings[i] > ratings[i + 1]) {
                candies[i] = Math.max(candies[i], candies[i + 1] + 1);
            }
        }

        int totalCandy = 0;
        for (int candy : candies) {
            totalCandy += candy;
        }

        return totalCandy;

         */
    }

    public static void main(String[] args) {

        int[] ratings = {1, 2, 3, 2, 1, 1, 2};
        System.out.println("Ratings: " + Arrays.toString(ratings));

        System.out.println("Minimum Candies: " + candy(ratings));
    }
}
