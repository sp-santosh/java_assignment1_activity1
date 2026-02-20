/**
 * File: Question15.java
 * Description: Creates a frequency map from a given String,
 *              mapping each character to the number of times
 *              it appears in the String.
 *
 * Example: "hello" → {h=1, e=1, l=2, o=1}
 */
import java.util.HashMap;
import java.util.Map;

public class Question15 {

    /**
     * Builds a character frequency map from the given input String.
     *
     * @param input - the String to analyse
     * @return a Map where each key is a Character and the value
     *         is how many times that character appears in the String
     * @throws IllegalArgumentException if input is null or empty
     */
    public static Map<Character, Integer> buildFrequencyMap(String input) {

        // Validate that the input is not null
        if (input == null) {
            throw new IllegalArgumentException("Input string must not be null.");
        }

        // Validate that the input is not empty
        if (input.isEmpty()) {
            throw new IllegalArgumentException("Input string must not be empty.");
        }

        // Initialise a HashMap to store character → count pairs
        Map<Character, Integer> frequencyMap = new HashMap<>();

        // Iterate over each character in the string using toCharArray()
        for (char c : input.toCharArray()) {
            // getOrDefault(c, 0): if 'c' exists in the map, get its count;
            // otherwise return 0. Then increment by 1 and store it back.
            frequencyMap.put(c, frequencyMap.getOrDefault(c, 0) + 1);
        }

        return frequencyMap;
    }

    /**
     * Main method to demonstrate the buildFrequencyMap function.
     */
    public static void main(String[] args) {
        // Test with "hello"
        Map<Character, Integer> map1 = buildFrequencyMap("hello");
        System.out.println("Frequency map for 'hello': " + map1);
        // Expected: {h=1, e=1, l=2, o=1}

        // Test with "aabbcc"
        Map<Character, Integer> map2 = buildFrequencyMap("aabbcc");
        System.out.println("Frequency map for 'aabbcc': " + map2);
        // Expected: {a=2, b=2, c=2}
    }
}
