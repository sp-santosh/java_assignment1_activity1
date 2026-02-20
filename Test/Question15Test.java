/**
 * File: Question15Test.java
 * Description: JUnit 5 test class for Question15 - buildFrequencyMap().
 *              Tests correct frequency counts, single characters,
 *              spaces and special characters, and invalid inputs.
 */
import org.junit.jupiter.api.Test;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

public class Question15Test {

    /**
     * Test: "hello" → {h=1, e=1, l=2, o=1}
     */
    @Test
    public void testHello() {
        Map<Character, Integer> map = Question15.buildFrequencyMap("hello");

        assertEquals(1, map.get('h'), "h should appear 1 time");
        assertEquals(1, map.get('e'), "e should appear 1 time");
        assertEquals(2, map.get('l'), "l should appear 2 times");
        assertEquals(1, map.get('o'), "o should appear 1 time");
    }

    /**
     * Test: "aabbcc" → {a=2, b=2, c=2}
     */
    @Test
    public void testAllPairs() {
        Map<Character, Integer> map = Question15.buildFrequencyMap("aabbcc");

        assertEquals(2, map.get('a'), "a should appear 2 times");
        assertEquals(2, map.get('b'), "b should appear 2 times");
        assertEquals(2, map.get('c'), "c should appear 2 times");
    }

    /**
     * Test: Single character "x" → {x=1}
     */
    @Test
    public void testSingleCharacter() {
        Map<Character, Integer> map = Question15.buildFrequencyMap("x");

        assertEquals(1, map.size(), "Map should have exactly 1 entry");
        assertEquals(1, map.get('x'), "x should appear 1 time");
    }

    /**
     * Test: "hello world" includes a space → space counted as character
     */
    @Test
    public void testStringWithSpace() {
        Map<Character, Integer> map = Question15.buildFrequencyMap("hello world");

        assertTrue(map.containsKey(' '),
                "Space character should be counted in the frequency map");
        assertEquals(1, map.get(' '), "Space should appear exactly 1 time");
    }

    /**
     * Test: All same characters "aaaa" → {a=4}
     */
    @Test
    public void testAllSameCharacters() {
        Map<Character, Integer> map = Question15.buildFrequencyMap("aaaa");

        assertEquals(1, map.size(), "Map should have exactly 1 unique character");
        assertEquals(4, map.get('a'), "a should appear 4 times");
    }

    /**
     * Test: Map size equals number of unique characters in the string
     */
    @Test
    public void testMapSizeEqualsUniqueChars() {
        Map<Character, Integer> map = Question15.buildFrequencyMap("abcde");

        // "abcde" has 5 unique characters → map should have 5 entries
        assertEquals(5, map.size(),
                "Map size should equal the number of unique characters");
    }

    /**
     * Test: Null input → IllegalArgumentException
     */
    @Test
    public void testNullInput() {
        assertThrows(IllegalArgumentException.class,
                () -> Question15.buildFrequencyMap(null),
                "Null input should throw IllegalArgumentException");
    }

    /**
     * Test: Empty string → IllegalArgumentException
     */
    @Test
    public void testEmptyString() {
        assertThrows(IllegalArgumentException.class,
                () -> Question15.buildFrequencyMap(""),
                "Empty string should throw IllegalArgumentException");
    }
}
