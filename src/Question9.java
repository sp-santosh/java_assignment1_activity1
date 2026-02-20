/**
 * File: Question9.java
 * Description: Checks if two words are anagrams of each other.
 *              Two words are anagrams if they contain exactly the same
 *              characters in any order (case-insensitive).
 *
 * Approach: Sort both words' characters alphabetically and compare.
 *           If sorted arrays are identical → anagrams.
 */
import java.util.Arrays;

public class Question9 {

    /**
     * Determines if two words are anagrams of each other.
     *
     * @param word1 - the first word
     * @param word2 - the second word
     * @return true if word1 and word2 are anagrams, false otherwise
     * @throws IllegalArgumentException if either word is null or empty
     */
    public static boolean isAnagram(String word1, String word2) {

        // Check that neither word is null
        if (word1 == null || word2 == null) {
            throw new IllegalArgumentException("Words must not be null.");
        }

        // Check that neither word is empty after trimming
        if (word1.trim().isEmpty() || word2.trim().isEmpty()) {
            throw new IllegalArgumentException("Words must not be empty.");
        }

        // Convert both words to lowercase for case-insensitive comparison
        // Then convert to a char array for sorting
        char[] chars1 = word1.toLowerCase().toCharArray();
        char[] chars2 = word2.toLowerCase().toCharArray();

        // Sort both char arrays alphabetically
        Arrays.sort(chars1);
        Arrays.sort(chars2);

        // If both sorted arrays are equal, the words are anagrams
        return Arrays.equals(chars1, chars2);
    }

    /**
     * Main method to demonstrate the isAnagram function.
     */
    public static void main(String[] args) {
        System.out.println("listen / silent:   " + isAnagram("listen", "silent"));     // true
        System.out.println("Triangle / Integral:" + isAnagram("Triangle", "Integral")); // true
        System.out.println("hello / world:     " + isAnagram("hello", "world"));       // false
        System.out.println("Astronomer / Moon starer:" + isAnagram("Astronomer", "Moonstarer")); // true
    }
}
