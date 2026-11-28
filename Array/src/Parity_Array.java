/**
 Given array arr1, Construct an array arr2 of the same length such that all elements in arr2 have the same parity
 Same-parity: They must be either all odd or all even

 For each arr1[i], choose either:
 - Keep the number: arr2[i] = arr1[i]
 - Subtract another element: arr2[i] = arr1[i] - arr1[j], where j != i

 The resulting value must satisfy: arr2[i] >= 1

 Approach: Greedy
 - Time Complexity: O(n)
 - Space Complexity: O(1)

 if min element is odd, we can make parity array of all odd ONLY
 */

public class Parity_Array {


    public static boolean canMakeSameParity(int[] arr) {

        int[] arr2 = new int[arr.length];

        int min = Integer.MAX_VALUE;
        boolean hasOdd = false;
        boolean hasEven = false;

        for (int x : arr) {
            min = Math.min(min, x);

            if (x % 2 == 0) {
                hasEven = true;
            } else {
                hasOdd = true;
            }
        }

        if (!hasOdd || !hasEven) {
            return true;
        }

        if (min % 2 == 1) {
            return true;
        }

        return false;
    }
}
