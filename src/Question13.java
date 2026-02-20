/**
 * File: Question13.java
 * Description: Searches for a target String within a 2D array of Strings.
 *              Returns the [row, column] position if found,
 *              or null if the target is not in the array.
 */
public class Question13 {

    /**
     * Searches for a target String in a 2D String array.
     *
     * @param matrix - the 2D String array to search through
     * @param target - the String to find
     * @return int[] {row, col} if found; null if not found
     * @throws IllegalArgumentException if matrix or target is null
     */
    public static int[] searchIn2DArray(String[][] matrix, String target) {

        // Validate that the matrix is not null
        if (matrix == null) {
            throw new IllegalArgumentException("Matrix must not be null.");
        }

        // Validate that the target string is not null
        if (target == null) {
            throw new IllegalArgumentException("Target string must not be null.");
        }

        // Traverse each row in the 2D array
        for (int row = 0; row < matrix.length; row++) {

            // Traverse each column in the current row
            for (int col = 0; col < matrix[row].length; col++) {

                // Use .equals() to compare String values (never use == for Strings)
                if (target.equals(matrix[row][col])) {
                    // Return position as {row, col} when target is found
                    return new int[]{row, col};
                }
            }
        }

        // Target was not found anywhere in the matrix
        return null;
    }

    /**
     * Main method to demonstrate the searchIn2DArray function.
     */
    public static void main(String[] args) {
        String[][] grid = {
                {"apple",  "banana",     "cherry"},
                {"date",   "elderberry", "fig"},
                {"grape",  "honeydew",   "kiwi"}
        };

        int[] pos = searchIn2DArray(grid, "elderberry");
        if (pos != null) {
            System.out.println("Found 'elderberry' at row=" + pos[0] + ", col=" + pos[1]);
        }

        int[] notFound = searchIn2DArray(grid, "mango");
        System.out.println("Found 'mango': " + notFound); // null
    }
}
