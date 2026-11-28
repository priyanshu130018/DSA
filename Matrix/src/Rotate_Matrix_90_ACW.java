/**
 Rotate the given square matrix by 90° clockwise

 Approach: Transpose + Reverse
 - Time Complexity: O(n²)
 - Space Complexity: O(1)
 **/

public class Rotate_Matrix_90_ACW {

    public static void rotate(int[][] matrix) {

        // Transpose
        for (int i = 0; i < matrix.length; i++) {
            for (int j = i + 1; j < matrix[i].length; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }

        // Reverse each column
        for (int j = 0; j < matrix.length; j++) {

            int top = 0;
            int bottom = matrix.length - 1;

            while (top < bottom) {

                int temp = matrix[top][j];
                matrix[top][j] = matrix[bottom][j];
                matrix[bottom][j] = temp;

                top++;
                bottom--;
            }
        }


    }

    public static void display(int[][] matrix) {
        for (int[] row : matrix) {
            for (int val : row) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {

        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        System.out.println("Original Matrix:");
        display(matrix);

        rotate(matrix);
        System.out.println("\nMatrix After 90° Clockwise Rotation:");
        display(matrix);
    }
}
