/**
 Find the minimum eating speed needed to finish all banana piles within the given hours.

 Approach: Binary Search
 - Time Complexity: O(n log n)
 - Space Complexity: O(1)
 **/

import java.util.*;

public class Koko_Eating_Bananas {

    // Approach: Binary Search
    public static int minEatingSpeed(int[] piles, int hr) {

        int left = 1;
        int right = 0;

        for (int p : piles) {
            right = Math.max(right, p);
        }

        while (left < right) {
            int mid = left + (right - left) / 2;

            long hours = 0;

            for (int pile : piles) {
                hours += (pile + mid - 1) / mid;
            }

            if (hours <= hr) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        return left;
    }

    public static void main(String[] args) {

        int[] piles = {3, 6, 7, 11};
        int hr = 8;

        System.out.println("Piles: " + Arrays.toString(piles));
        System.out.println("Hours: " + hr);

        System.out.println("Minimum Eating Speed: " + minEatingSpeed(piles, hr));
    }
}
