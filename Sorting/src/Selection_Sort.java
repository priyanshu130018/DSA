/**
 Selection Sort
 - Time Complexity: O(n²)
 - Space Complexity: O(1)
 */

import java.util.Arrays;

public class Selection_Sort {

    // Selection Sort: Find the smallest element and place it at the beginning and repeat
    public static void selectionSort(int[] arr) {

        for (int i = 0; i < arr.length - 1; i++) {
            int min = i;
            for (int j= i + 1; j < arr.length; j++) {
                if (arr[min] > arr[j]) {
                    min = j;
                }
            }
            if (min != i) {
                int temp = arr[i];
                arr[i] = arr[min];
                arr[min] = temp;
            }
        }
    }

    public static void main(String[] args) {

        int[] arr = {8, 3, 1, 7, 4, 2, 9};
        System.out.println("Original Array: " + Arrays.toString(arr));

        selectionSort(arr);
        System.out.println("New Array: " + Arrays.toString(arr));

    }
}
