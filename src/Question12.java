/**
 * File: Question12.java
 * Description: Separates an array of integers into odd and even values.
 *              A boolean parameter controls which array is returned.
 *
 * @param returnOdd - if true, returns the odd numbers array
 *                    if false, returns the even numbers array
 */
public class Question12 {

    /**
     * Filters and returns either odd or even numbers from the input array.
     *
     * @param numbers   - the original array of integers
     * @param returnOdd - true to return odds, false to return evens
     * @return array containing only odd or only even numbers
     * @throws IllegalArgumentException if the input array is null
     */
    public static int[] separateOddEven(int[] numbers, boolean returnOdd) {

        // Validate input is not null
        if (numbers == null) {
            throw new IllegalArgumentException("Input array must not be null.");
        }

        // First pass: count how many qualifying numbers exist
        // This helps allocate the exact-sized result array
        int count = 0;
        for (int num : numbers) {
            // num % 2 != 0 means odd; num % 2 == 0 means even
            // Use Math.abs to handle negative numbers correctly
            if (returnOdd && Math.abs(num) % 2 != 0) count++;
            if (!returnOdd && Math.abs(num) % 2 == 0) count++;
        }

        // Allocate a result array of the exact required size
        int[] result = new int[count];
        int index = 0;

        // Second pass: populate the result array with qualifying numbers
        for (int num : numbers) {
            if (returnOdd && Math.abs(num) % 2 != 0) result[index++] = num;
            if (!returnOdd && Math.abs(num) % 2 == 0) result[index++] = num;
        }

        return result;
    }

    /**
     * Main method to demonstrate the separateOddEven function.
     */
    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

        // Get odds (returnOdd = true)
        int[] odds = separateOddEven(numbers, true);
        System.out.print("Odds:  ");
        for (int n : odds) System.out.print(n + " ");  // 1 3 5 7 9

        // Get evens (returnOdd = false)
        int[] evens = separateOddEven(numbers, false);
        System.out.print("\nEvens: ");
        for (int n : evens) System.out.print(n + " "); // 2 4 6 8 10
    }
}
