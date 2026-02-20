/**
 * File: Question11.java
 * Description: Concatenates all elements of a String array in reverse order
 *              and returns the result as a single String.
 *
 * Example: {"Hello", " ", "World"} → "World Hello"
 */
public class Question11 {

    /**
     * Concatenates String array elements from last index to first index.
     *
     * @param arr - the input array of Strings
     * @return a single concatenated String with elements in reverse order
     * @throws IllegalArgumentException if array is null or empty
     */
    public static String reverseConcat(String[] arr) {

        // Validate that input array is not null
        if (arr == null) {
            throw new IllegalArgumentException("Input array must not be null.");
        }

        // Validate that input array has at least one element
        if (arr.length == 0) {
            throw new IllegalArgumentException("Input array must not be empty.");
        }

        // StringBuilder is used for efficient string concatenation in loops
        StringBuilder sb = new StringBuilder();

        // Iterate backwards from the last element to the first
        for (int i = arr.length - 1; i >= 0; i--) {
            sb.append(arr[i]); // Append each element to the result
        }

        // Return the fully concatenated reversed string
        return sb.toString();
    }

    /**
     * Main method to demonstrate the reverseConcat function.
     */
    public static void main(String[] args) {
        String[] words = {"Hello", " ", "World"};
        System.out.println(reverseConcat(words)); // "World Hello"

        String[] letters = {"a", "b", "c", "d"};
        System.out.println(reverseConcat(letters)); // "dcba"

        String[] single = {"only"};
        System.out.println(reverseConcat(single)); // "only"
    }
}
