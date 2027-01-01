/**
 Find the maximum product that can be obtained from continuous subarray of the given array

 Approach: DP
 -  Time Complexity: O(n)
 -  Space Complexity: O(1)

 Approach: Prefix-Suffix Method
 -  Time Complexity: O(n)
 -  Space Complexity: O(1)

 Integer.MIN_VALUE = -2147483648
 **/

import java.util.Arrays;

public class Max_Subarray_Product {

    public static int MaxProduct(int[] arr) {
        // Approach 1: DP

        int curMax = 1;
        int curMin = 1;
        int maxProd = arr[0];

        for (int val : arr) {
            // -2,3,-4
            int prevMax = curMax;
            int prevMin = curMin;

            curMax = Math.max(val,
                      Math.max(prevMax * val, prevMin * val) );

            curMin = Math.min(val,
                      Math.min(prevMax * val, prevMin * val) );

            maxProd = Math.max(maxProd, curMax);
        }
        return maxProd;



        /*
        // Approach: Prefix-Suffix Method

        int n = arr.length;
        int prefix = 1, suffix = 1;
        int maxProd = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            if(prefix == 0) prefix = 1;
            if(suffix == 0) suffix = 1;

            prefix *= arr[i];
            suffix *= arr[n-1-i];

            maxProd = Math.max(maxProd, Math.max(prefix, suffix));
        }
        return maxProd;
        */

    }

    public static void main(String[] args) {

        int[] arr = {2, 3, -2, 4};
        System.out.println("Array: " + Arrays.toString(arr));

        int res = MaxProduct(arr);
        System.out.println("Maximum subarray product: " + res);
    }
}

