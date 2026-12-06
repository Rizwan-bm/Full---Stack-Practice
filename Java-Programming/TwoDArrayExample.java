public class TwoDArrayExample {
    public static void main(String[] args) {
        // Declare and initialize a 2D array (3 rows, 3 columns)
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        // Outer loop for rows
        for (int[] matrix1 : matrix) {
            // Inner loop for columns
            for (int j = 0; j < matrix1.length; j++) {
                System.out.print(matrix1[j] + " ");
            }
            System.out.println(); // Move to the next line after each row
        }
    }
}