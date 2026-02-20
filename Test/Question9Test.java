/**
 * File: Question9Test.java
 * Description: JUnit 5 test class for Question9 - isAnagram().
 *              Tests valid anagrams, non-anagrams, case-insensitivity,
 *              same word, single characters, and invalid inputs.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Question9Test {

    /** Test: "listen" and "silent" are anagrams */
    @Test
    public void testValidAnagram() {
        assertTrue(Question9.isAnagram("listen", "silent"),
                "'listen' and 'silent' should be anagrams");
    }

    /** Test: "hello" and "world" are NOT anagrams */
    @Test
    public void testNotAnagram() {
        assertFalse(Question9.isAnagram("hello", "world"),
                "'hello' and 'world' should NOT be anagrams");
    }

    /** Test: "Triangle" and "Integral" → anagram (mixed case) */
    @Test
    public void testCaseInsensitiveAnagram() {
        assertTrue(Question9.isAnagram("Triangle", "Integral"),
                "'Triangle' and 'Integral' should be anagrams (case-insensitive)");
    }

    /** Test: Same word → always an anagram of itself */
    @Test
    public void testSameWord() {
        assertTrue(Question9.isAnagram("java", "java"),
                "A word should always be an anagram of itself");
    }

    /** Test: Single identical characters → anagram */
    @Test
    public void testSingleCharAnagram() {
        assertTrue(Question9.isAnagram("a", "a"),
                "Single identical character should be an anagram");
    }

    /** Test: Single different characters → not an anagram */
    @Test
    public void testSingleCharNotAnagram() {
        assertFalse(Question9.isAnagram("a", "b"),
                "Different single characters should NOT be anagrams");
    }

    /** Test: Different length words → not an anagram */
    @Test
    public void testDifferentLengths() {
        assertFalse(Question9.isAnagram("abc", "ab"),
                "Words of different lengths should NOT be anagrams");
    }

    /** Test: Null input → IllegalArgumentException */
    @Test
    public void testNullInput() {
        assertThrows(IllegalArgumentException.class,
                () -> Question9.isAnagram(null, "hello"),
                "Null word1 should throw IllegalArgumentException");
    }

    /** Test: Empty string → IllegalArgumentException */
    @Test
    public void testEmptyInput() {
        assertThrows(IllegalArgumentException.class,
                () -> Question9.isAnagram("", "hello"),
                "Empty word1 should throw IllegalArgumentException");
    }
}
