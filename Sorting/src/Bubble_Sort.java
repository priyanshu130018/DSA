/**
 Bubble Sort

 Time Complexity:
 - Best Case:  O(n)
 - Average Case:  O(n²)
 - Worst Case:  O(n²)

 Space Complexity:  O(1)
 **/

import java.util.Arrays;

public class Bubble_Sort {

    // BubbleSort Optimized: Compare neighbouring elements and swap
    public static void bubbleSort(int[] arr) {

        boolean swapped;
        for (int i = 0; i < arr.length - 1; i++) {
            swapped = false;

            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {

                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) break;
        }
    }

    /*
    // BubbleSort

    public static void bubbleSort(int[] arr) {

        int low = 0;
        int high = arr.length-1;

        while (low < high) {
            for (int j=low; j<high; j++) {

                if (arr[j] > arr[j+1]) {
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
            high--;
        }
    }
     */

    public static void main(String[] args) {

        int[] arr = {8, 3, 1, 7, 4, 2, 9};
        System.out.println("Original Array: " + Arrays.toString(arr));

        bubbleSort(arr);
        System.out.println("New Array: " + Arrays.toString(arr));

    }
}
