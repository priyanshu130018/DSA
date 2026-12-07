/**
 Alice and Bob have candy boxes. Find one candy box from each
 that they can swap so both have an equal total number of candies.

 Approach: HashSet
 - Time Complexity: O(n + m)
 - Space Complexity: O(1)

 Approach: Brute Force
 - Time Complexity: O(n * m)
 - Space Complexity: O(1)
*/

import java.util.*;

public class Fair_Candy_Swap {

    public static int[] fairCandySwap(int[] aliceSizes, int[] bobSizes) {

        // Approach:HashSet

        int sumA = 0;
        int sumB = 0;

        for (int x : aliceSizes) {
            sumA += x;
        }

        for (int x : bobSizes) {
            sumB += x;
        }

        int diff = (sumA - sumB) / 2;

        HashSet<Integer> set = new HashSet<>();

        for (int x : bobSizes) {
            set.add(x);
        }

        for (int a : aliceSizes) {

            int b = a - diff;

            if (set.contains(b)) {
                return new int[]{a, b};
            }
        }

        return new int[]{};


        /*
        // Approach: Brute Force

        int sumA = 0;
        int sumB = 0;

        for (int x : aliceSizes) {
            sumA += x;
        }

        for (int x : bobSizes) {
            sumB += x;
        }

        for (int i = 0; i < aliceSizes.length; i++) {

            for (int j = 0; j < bobSizes.length; j++) {

                int newA = sumA - aliceSizes[i] + bobSizes[j];
                int newB = sumB - bobSizes[j] + aliceSizes[i];

                if (newA == newB) {
                    return new int[]{aliceSizes[i], bobSizes[j]};
                }
            }
        }

        return new int[]{};

         */
    }

    public static void main(String[] args) {

        int[] aliceSizes = {1, 1};
        int[] bobSizes = {2, 2};

        System.out.println("Alice: " + Arrays.toString(aliceSizes));
        System.out.println("Bob: " + Arrays.toString(bobSizes));

        System.out.println("Fair Candy Swap: " + Arrays.toString(fairCandySwap(aliceSizes, bobSizes)));
    }
}
